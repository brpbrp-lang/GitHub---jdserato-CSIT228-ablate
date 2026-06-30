package Jun30;

import java.util.ArrayList;
import java.util.List;

public class BakeryMain {
    public static void main(String[] args) {
        List<String> breads = new ArrayList<>();
        BakerRunnable baker = new BakerRunnable(breads);
        BakerRunnable baker2 = new BakerRunnable(breads);
        CashierRunnable cashier = new CashierRunnable(breads);
        CashierRunnable cashier2 = new CashierRunnable(breads);
        Runnable[] runnables = {baker, cashier, baker2, cashier2};
        Thread[] threads = new Thread[runnables.length];
        for (int i = 0; i < runnables.length; i++) {
            threads[i] = new Thread(runnables[i]);
        }
        for (Thread t : threads) {
            t.start();
        }
    }
}
