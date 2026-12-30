package concurrentCollection;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

public class LinkedBlockingDemo3 {
    static final String KRAJ = "KRAJ";

    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<String> row = new LinkedBlockingQueue<>(100);
        long start = System.currentTimeMillis();

        try (ExecutorService workers = Executors.newFixedThreadPool(2)) {
            for (int i = 0; i < 2; i++) {
                workers.submit(() -> {
                    while (true) {
                        String email = row.take();
                        if (email.equals(KRAJ)) return null;
                        Thread.sleep(1000);
                        System.out.println("Poslat: " + email);
                    }
                });
            }
            for (int i = 1; i <= 6; i++) {
                row.put("client" + i + "@mail.com");
                System.out.println("Rezervacija " + i + " posle " + (System.currentTimeMillis() - start) + " ms");
            }
            row.put("KRAJ");
            row.put("KRAJ");
        }
        System.out.println("Sve ostalo posle " +
                (System.currentTimeMillis() - start) + " ms");
    }
}
