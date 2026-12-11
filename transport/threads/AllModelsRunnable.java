package transport.threads;

import java.util.concurrent.locks.ReentrantLock;

import transport.Vehicle;

public class AllModelsRunnable implements Runnable {
    private final Vehicle _vehicle;
    private final ReentrantLock _lock;

    public AllModelsRunnable(Vehicle vehicle, ReentrantLock lock) {
        _vehicle = vehicle;
        _lock = lock;
    }

    @Override
    public void run() {
        _lock.lock();

        try {
            for (String name : _vehicle.getModelNames()) {
                System.out.println("Модель: " + name);
            }
        } finally {
            _lock.unlock();
        }
    }
}
