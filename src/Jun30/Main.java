package Jun30;

import java.util.Scanner;

public class Main {
    static ThreadSafeCounter counter = new ThreadSafeCounter();
    public static void main(String[] args) {

        int num = 20;
        PrimeRunnable[] runnable = new PrimeRunnable[num];
        int total = 1_000_000;
        int div = total / num;
        for (int i = 0; i < num; i++) {
            runnable[i] = new PrimeRunnable(div * i + 1, i == num-1 ? total : div * (i+1));
        }
        Thread[] thread = new Thread[num];
        for (int i = 0; i < num; i++) {
            thread[i] = new Thread(runnable[i]);
//            System.out.println(thread[i].isAlive());
        }
        long startTime = System.currentTimeMillis();
        for (Thread t : thread) {
            t.start();
//            System.out.println("AFTER START: " + t.isAlive());
        }
        try {
//            Thread.sleep(1_000);
            for (Thread t : thread) {
                t.join();
            }
        } catch (InterruptedException _) {

        }
//        System.out.println("AFTER JOIN: " + thread[0].isAlive());
        long endTime = System.currentTimeMillis();
//        for (PrimeRunnable r : runnable)
//        {
//            totalCount += r.getCount();
//        }
        System.out.println(counter.getCount());
        System.out.println("ELAPSED TIME = " + (endTime - startTime));
        System.out.println("MAIN DONE");
    }
}
