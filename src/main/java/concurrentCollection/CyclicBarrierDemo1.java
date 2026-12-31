package concurrentCollection;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierDemo1 {

    public static void main(String[] args) {
        CyclicBarrier barrier = new CyclicBarrier(3,
                () -> System.out.println("--- Every task is done, move on."));

        for (int i = 0; i < 3; i++) {
            final int id = i;

            new Thread(() -> {
                for (int phase = 1; phase <= 2 ; phase++) {
                    try {
                        Thread.sleep((id + 1) * 500);
                        System.out.println("Thread " + id + " finished phase " + phase);
                        barrier.await();
                    } catch (InterruptedException | BrokenBarrierException e) {
                        throw new RuntimeException(e);
                    }
                }
            }).start();
        }
    }

}
