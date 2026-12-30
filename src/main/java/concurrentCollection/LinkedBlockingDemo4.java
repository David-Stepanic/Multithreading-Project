package concurrentCollection;

import java.util.concurrent.*;

public class LinkedBlockingDemo4 {
    public static void main(String[] args) {
        ThreadPoolExecutor pool = new ThreadPoolExecutor(
                2,4,0, TimeUnit.SECONDS, new LinkedBlockingQueue<>(3));

        for (int i = 1; i <= 7; i++) {
            int number = i;
            try {
                pool.execute(() -> {
                    try { Thread.sleep(1000); } catch (InterruptedException e) { return; }
                    System.out.println(Thread.currentThread().getName() + " done " + number);
                });
                System.out.println("Received " + i);
            } catch (RejectedExecutionException e) {
                System.out.println("REJECTED " + i);
            }
        }
        pool.shutdown();

    }
}
