package Jun30;

public class ThreadSafeCounter {
    private int count;

    public ThreadSafeCounter() {
        count = 0;
    }

    synchronized public void increment() {
        count++;
    }

    synchronized public int getCount() {
        return count;
    }
}
