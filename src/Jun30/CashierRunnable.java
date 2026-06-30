package Jun30;

import java.util.List;

public class CashierRunnable implements Runnable{
    private List<String> breads;
    private static int ID = 1;
    private int id;

    public CashierRunnable(List<String> breads) {
        this.breads = breads;
        id = ID++;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(1_000);
                synchronized (breads) {
                    if (breads.isEmpty()) {
                        breads.wait();
                    }
                    System.out.println("Cashier " + id + " is selling " + breads.removeFirst());
                }

            } catch (InterruptedException _) {}
        }
    }
}
