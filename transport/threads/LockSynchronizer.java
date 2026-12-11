package transport.threads;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

import transport.Vehicle;

public class LockSynchronizer {
    private final Vehicle _vehicle;
    private final ReentrantLock _lock = new ReentrantLock();
    private final Condition _modelsPrintedCondition = _lock.newCondition();
    private boolean _modelsPrinted = false;

    public LockSynchronizer(Vehicle vehicle) {
        _vehicle = vehicle;
    }

    public void printModels() {
        _lock.lock();

        try {
            for (String name : _vehicle.getModelNames()) {
                System.out.println("Модель: " + name);
            }
            _modelsPrinted = true;
            _modelsPrintedCondition.signalAll();
        } finally {
            _lock.unlock();
        }
    }

    public void printPrices() throws InterruptedException {
        _lock.lock();

        try {
            while (!_modelsPrinted) {
                _modelsPrintedCondition.await();
            }
            for (double price : _vehicle.getModelPrices()) {
                System.out.println("Цена: " + price);
            }
        } finally {
            _lock.unlock();
        }
    }
}
