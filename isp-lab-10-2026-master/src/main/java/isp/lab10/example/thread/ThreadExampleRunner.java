package isp.lab10.example.thread;

public class ThreadExampleRunner {
    public static void main(String[] args) {
        Counter counter = new Counter();
        IncrementThread incrementThread1 = new IncrementThread(counter);
        incrementThread1.start();

        IncrementThread incrementThread2 = new IncrementThread(counter);
        incrementThread2.start();

        IncrementThread incrementThread3 = new IncrementThread(counter);
        incrementThread3.start();

        IncrementThread incrementThread4 = new IncrementThread(counter);
        incrementThread4.start();

        Runnable runnable = () -> {
            for (int i = 0; i < 10000; i++) {
                counter.increment();
            }
        };

        Thread incrementThread5 = new Thread(runnable);
        incrementThread5.start();

        try {
            incrementThread1.join();
            incrementThread2.join();
            incrementThread3.join();
            incrementThread4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(counter.getCount());
    }
}
