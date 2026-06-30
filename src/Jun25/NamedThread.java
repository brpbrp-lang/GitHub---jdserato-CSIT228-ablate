package Jun25;

public class NamedThread extends Thread{
    private String name;

    public NamedThread(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println("Greetings from thread " + name);
    }
}
