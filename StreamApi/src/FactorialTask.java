import java.math.BigInteger;
import java.util.concurrent.RecursiveTask;

public class FactorialTask extends RecursiveTask<Long> {

    private final int start;
    private final int end;
    private final int THRESHOLD = 5;

    public FactorialTask(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public FactorialTask(int n) {
        this(1, n);
    }

    @Override
    protected Long compute() {

        if ((end - start) <= THRESHOLD) {
            long res = 1;
            for (int i = start; i <= end; i++) {
                res *= i;
            }
            return res;
        }

        int mid = (end+start)/2;

        FactorialTask leftTask = new FactorialTask(start, mid);
        FactorialTask rightTask = new FactorialTask(mid + 1, end);

        leftTask.fork();

        Long rightResult = rightTask.compute();

        Long leftResult = leftTask.join();

        return rightResult * leftResult;

    }
}
