import java.util.Random;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class ComplexTask implements Runnable {

    private final int touristId;
    private final String item;
    private final CyclicBarrier barrier;
    private final StringBuilder result;
    private final Random random = new Random();


    public ComplexTask(int touristId, String item, CyclicBarrier barrier, StringBuilder result) {
        this.touristId = touristId;
        this.item = item;
        this.barrier = barrier;
        this.result = result;
    }


    @Override
    public void run() {
        try {
            execute();

           synchronized (result){
               result.append("Турист ")
                       .append(touristId)
                       .append(" собрал ").append(item)
                       .append("\n");
           }

            int waitPosition = barrier.await();

            if (waitPosition == 0) {
                System.out.println("Все готовы");
            }
        } catch (InterruptedException | BrokenBarrierException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void execute() {
        try {
            Thread.sleep(random.nextInt(3000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
