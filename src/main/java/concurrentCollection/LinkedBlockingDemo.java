package concurrentCollection;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class LinkedBlockingDemo {
    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> noLimit = new LinkedBlockingQueue<>();
        BlockingQueue<Integer> withLimit = new LinkedBlockingQueue<>(3);

        System.out.println(noLimit.remainingCapacity() + " no limit: remaining capacity");

        for (int i = 1; i <= 5; i++) {
            noLimit.put(i);
            System.out.println("No limit: " + i);
        }
        for (int i = 1; i <= 5; i++) {
            withLimit.put(i);
            System.out.println("With limit: " + i);
        }
        System.out.println("End!");
    }
}
