package Jun25;

import static Jun25.Main2.isPrime;

public class PrimeRunnable implements Runnable{
    private int start, end;
    private int count;

    public PrimeRunnable(int start, int end) {
        this.start = start;
        this.end = end;
        count = 0;
    }

    @Override
    public void run() {
        for (int i = start; i <= end; i++) {
            count += isPrime(i) ? 1 : 0;
        }
    }

    public int getCount() {
        return count;
    }
}
