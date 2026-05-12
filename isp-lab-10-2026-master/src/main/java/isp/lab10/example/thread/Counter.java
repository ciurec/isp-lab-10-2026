package isp.lab10.example.thread;

public class Counter {

    private int count;

    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}
