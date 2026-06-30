package Jun30;

import java.util.List;

public class BakerRunnable implements Runnable{
    private List<String> breads;
    private static int ID = 1;
    private int id;

    public BakerRunnable(List<String> breads) {
        this.breads = breads;
        id = ID++;
    }

    @Override
    public void run() {
        while (true) {
            System.out.print("Baker " + id + " is making 2 breads." );
            breads.add("Spanish Bread");
            breads.add("Malunggay Bread");
            synchronized (breads) {
                breads.notifyAll();
            }
            System.out.println("TOTAL: " + breads.size());
            try {
                Thread.sleep(2_000);
            } catch (InterruptedException _) {

            }
        }
    }
}
