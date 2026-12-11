package transport.threads;

import transport.Vehicle;

public class ModelThread extends Thread {
    private final Vehicle _vehicle;

    public ModelThread(Vehicle vehicle) {
        _vehicle = vehicle;
    }

    @Override
    public void run() {
        String[] names = _vehicle.getModelNames();

        for (String name : names) {
            System.out.println("Модель: " + name);
        }
    }
}
