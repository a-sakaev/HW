import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class ComplexTaskExecutor {

    private static final List<String> items = Arrays.asList(
            "Палатка",
            "Еда",
            "Спальник"
    );

    private final int numberOfTasks;

    public ComplexTaskExecutor(int numberOfTasks) {
        this.numberOfTasks = numberOfTasks;
    }

    public void executeTasks(int numbersOfTasks) {

        System.out.println("Количество туристов - " + numbersOfTasks);

        ExecutorService executorService = Executors.newFixedThreadPool(numbersOfTasks);

        StringBuilder result = new StringBuilder();

        CyclicBarrier barrier = new CyclicBarrier(numbersOfTasks, () -> {
            System.out.println("\nРезультаты: ");
            System.out.println(result);
        });

        for (int i = 0; i < numberOfTasks; i++) {

            String item = items.get(i % items.size());

            executorService.execute(new ComplexTask(i + 1, item, barrier, result));

        }

        executorService.shutdown();

    }

    public static void main(String[] args) {
        ComplexTaskExecutor taskExecutor = new ComplexTaskExecutor(5); // Количество задач для выполнения

        Runnable testRunnable = () -> {
            System.out.println(Thread.currentThread().getName() + " started the test.");

            // Выполнение задач
            taskExecutor.executeTasks(5);

            System.out.println(Thread.currentThread().getName() + " completed the test.");
        };

        Thread thread1 = new Thread(testRunnable, "TestThread-1");
        Thread thread2 = new Thread(testRunnable, "TestThread-2");

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
