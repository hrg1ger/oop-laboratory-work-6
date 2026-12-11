package transport.threads;

import java.util.concurrent.locks.ReentrantLock;

import transport.Vehicle;

public class AllPricesRunnable implements Runnable {
    private final Vehicle _vehicle;
    private final ReentrantLock _lock;

    public AllPricesRunnable(Vehicle vehicle, ReentrantLock lock) {
        _vehicle = vehicle;
        _lock = lock;
    }

    @Override
    public void run() {
        _lock.lock();

        try {
            for (double price : _vehicle.getModelPrices()) {
                System.out.println("Цена: " + price);
            }
        } finally {
            _lock.unlock();
        }
    }
}

