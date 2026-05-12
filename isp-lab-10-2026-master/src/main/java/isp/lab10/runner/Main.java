package isp.lab10.runner;

import isp.lab10.racedemo.CarThread;
import isp.lab10.racedemo.SemaphoreThread;
import isp.lab10.ui.CarPanel;
import isp.lab10.ui.SemaphorePanel;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("Race!");
    }

    private static void startRace() {

        JFrame frame = new JFrame("Car Race");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        CarPanel carPanel = new CarPanel();

        frame.getContentPane().add(carPanel);
        frame.pack();
        frame.setSize(500, 300);
        frame.setVisible(true);

        CarThread car1 = new CarThread("Red car", carPanel);
        CarThread car2 = new CarThread("Blue car", carPanel);
        CarThread car3 = new CarThread("Green car", carPanel);
        CarThread car4 = new CarThread("Yellow car", carPanel);
    }

    private static void startSemaphore() {
        JFrame frame = new JFrame("Semaphore");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        SemaphorePanel semaphorePanel = new SemaphorePanel();

        frame.getContentPane().add(semaphorePanel);
        frame.pack();
        frame.setVisible(true);

        SemaphoreThread semaphoreThread = new SemaphoreThread(semaphorePanel);
        semaphoreThread.start();
    }
}
