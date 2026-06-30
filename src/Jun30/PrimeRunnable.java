package Jun30;

import static Jun30.Main.counter;

public class PrimeRunnable implements Runnable {
    private int start, end;

    public PrimeRunnable(int start, int end) {
        this.start = start;
        this.end = end;
    }

//    public int getCount() {
//        return count;
//    }


    @Override
    public void run() {
        for (int i = start; i <= end; i++) {
//            if (isPrime(i)) {
            counter.increment();
//            counter.count++;
//            }
        }
//        System.out.println("THREAD DONE");
    }

    private boolean isPrime(int n) {
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
