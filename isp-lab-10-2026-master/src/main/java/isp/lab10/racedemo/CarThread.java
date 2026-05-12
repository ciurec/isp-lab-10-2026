package isp.lab10.racedemo;

import isp.lab10.ui.CarPanel;

public class CarThread extends Thread {
    private String name;
    private int distance = 0;
    private CarPanel carPanel;

    public CarThread(String name, CarPanel carPanel) {
        //set thread name;
        setName(name);
        this.name = name;
        this.carPanel = carPanel;
    }

    public void run() {
        long startTime = System.currentTimeMillis();

        while (distance < 400) {
            // simulate the car moving at a random speed
            int speed = (int) (Math.random() * 10) + 1;
            distance += speed;

            carPanel.updateCarPosition(name, distance);

            try {
                // pause for a moment to simulate the passage of time
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        long endTime = System.currentTimeMillis();


//        todo use real time
        carPanel.carFinished(name, endTime - startTime);
    }
}