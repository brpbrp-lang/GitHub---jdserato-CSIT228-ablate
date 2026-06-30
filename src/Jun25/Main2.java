package Jun25;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Until what number? ");
        int n = sc.nextInt(); // 1_000_000
        int count = 0;
        int threads = 1;
        PrimeRunnable[] runnables = new PrimeRunnable[threads];
        int div = n / threads;
        for (int i = 0; i < threads; i++) {
            runnables[i] = new PrimeRunnable(i*div + 1, div * (i+1));
        }
        Thread[] thrs = new Thread[threads];
        int i=0;
        for (PrimeRunnable pr : runnables) {
            thrs[i] = new Thread(pr);
//            System.out.println(thrs[i].getState());
            thrs[i].start();
//            System.out.println(thrs[i].getState());
            i++;
        }
        try {
            for (Thread t : thrs) {
                t.join();
            }
        } catch (InterruptedException e) {
        }
        for (PrimeRunnable pr : runnables) {
            count += pr.getCount();
        }
        System.out.println("TOTAL COUNT = " + (count-1));
    }

    public static boolean isPrime(int n) {
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
