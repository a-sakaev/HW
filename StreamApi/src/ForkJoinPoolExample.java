import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;
import java.util.stream.Collectors;

public class ForkJoinPoolExample {
    public static void main(String[] args) {

        int n = 10;


        ForkJoinPool pool = new ForkJoinPool();
        FactorialTask task = new FactorialTask(n);

        long res = pool.invoke(task);

        System.out.println("Факториал числа " + n + " = " + res);

    }
}