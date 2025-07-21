import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @author wenshuiqing
 * @description
 * @creat 2025-07-10 20:19
 **/
public class SomePracticeTest {

    private static final String THREAD_PRINT_LOG = "%s: thread name is %s \n";

    static ThreadPoolExecutor executor = new ThreadPoolExecutor(
            5, 10, 1000,
            TimeUnit.MICROSECONDS,
            new ArrayBlockingQueue<>(20),
            r -> new Thread(r, "my-worker-" + r.hashCode()),
            new ThreadPoolExecutor.CallerRunsPolicy()
    );

    @Test
    public void simplePractice() {
        CompletableFuture<Integer> completableFuture = CompletableFuture.supplyAsync(() -> {
            System.out.printf(THREAD_PRINT_LOG, 1, Thread.currentThread().getName());
            return 1 + 2;
        }, executor);
        completableFuture.thenAcceptAsync(result -> {
            System.out.printf(THREAD_PRINT_LOG, 2, Thread.currentThread().getName());
            System.out.println("result = " +  result);
        }, executor);
    }

    @Test
    public void processExceptions() {
        CompletableFuture<Double> completableFuture = CompletableFuture.supplyAsync(() -> {
            Random random = new Random();
            double v = random.nextDouble(0, 1);
            if (v < 0.5) throw new RuntimeException("random number is " + v);
            return v;
        });
        CompletableFuture<Double> exceptionally = completableFuture.exceptionally(e -> {
            System.out.printf(THREAD_PRINT_LOG, 1, Thread.currentThread().getName());
            System.out.println(e.getCause().getClass());
            System.out.println(e.getCause().getMessage());
            return -1.0;
        });
        exceptionally.thenAccept(System.out::println);
    }

}
