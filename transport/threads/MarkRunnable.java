package transport.threads;

import transport.Vehicle;

public class MarkRunnable implements Runnable {
    private final Vehicle _vehicle;
    private final long _workMillis;

    public MarkRunnable(Vehicle vehicle, long workMillis) {
        _vehicle = vehicle;
        _workMillis = workMillis;
    }

    @Override
    public void run() {
        String thread = Thread.currentThread().getName();
        System.out.println(thread + " начал: " + _vehicle.getMark());

        try {
            Thread.sleep(_workMillis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        System.out.println(thread + " закончил: " + _vehicle.getMark());
    }
}
