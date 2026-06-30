package Jun25;

public class Main3 {
    public static void main(String[] args) {
        NamedThread thr1 = new NamedThread("Jay");
        NamedThread thr2 = new NamedThread("Vince");
        NamedRunnable run3 = new NamedRunnable("Serato");
        new Thread(run3).start();
        thr2.start();
        thr1.start();
        System.out.println("MAIN");
    }
}
