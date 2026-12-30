package concurrentCollection;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class LinkedBlockingDemo2 {
    public static void main(String[] args) throws InterruptedException {

        BlockingQueue<String> row = new LinkedBlockingQueue<>(2);

        System.out.println(row.offer("A"));
        System.out.println(row.offer("B"));
        System.out.println(row.offer("C"));
        System.out.println(row.offer("D",2, TimeUnit.SECONDS));

        System.out.println(row.peek());
        System.out.println(row.poll());
        System.out.println(row.poll());
        System.out.println(row.poll());

    }
}