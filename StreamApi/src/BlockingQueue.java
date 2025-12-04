public class BlockingQueue<E> {

    private final Object[] items;
    private int putIndex = 0;
    private int count = 0;
    private int takeIndex = 0;
    private final Object lock = new Object();

    public BlockingQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Емкость должна быть больше нуля");
        }
        this.items = new Object[capacity];
    }

    public void enqueue(E item) throws InterruptedException {

        if (item == null) {
            throw new NullPointerException("Значение не может быть null");
        }
        synchronized (lock) {
            while (count == items.length) {
                lock.wait();
            }
            items[putIndex] = item;

            if (++putIndex == items.length) {
                putIndex = 0;
            }
            count++;

            lock.notifyAll();

            System.out.println("Добавлен элемент " + item + "| Размер " + count);
        }

    }

    public E dequeue() throws InterruptedException {
        synchronized (lock) {
            while (count == 0) {
                lock.wait();
            }

            E item = (E) items[takeIndex];
            if (++takeIndex == items.length) {
                takeIndex = 0;
            }
            count--;

            lock.notifyAll();
            System.out.println("Извлечен " + item + "| Размер " + count);
            return item;
        }
    }

    public int size() {
        synchronized (lock) {
            return count;
        }
    }

    public static void main(String[] args) throws InterruptedException {

        BlockingQueue<String> queue = new BlockingQueue(3);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 0; i <= 5; i++) {
                    queue.enqueue("Task " + i);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 0; i <=5; i++){
                    queue.dequeue();
                    Thread.sleep(1000);
                }
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        System.out.println("Размер " + queue.size());



    }


}
