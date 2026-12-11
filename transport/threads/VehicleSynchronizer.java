package transport.threads;

import transport.Vehicle;

public class VehicleSynchronizer {
    private Vehicle _v;
    private volatile int _current = 0;
    private Object _lock = new Object();
    private boolean _set = false; // false — модель, true — цена

    public VehicleSynchronizer(Vehicle v) {
        _v = v;
    }

    public void printPrice() throws InterruptedException {
        synchronized (_lock) {
            double[] p = _v.getModelPrices();
            if (!canPrintPrice()) throw new InterruptedException();
            while (!_set)
                _lock.wait();
            System.out.println("Print price: " + p[_current++]);
            _set = false;
            _lock.notifyAll();
        }
    }

    public void printModel() throws InterruptedException {
        synchronized (_lock) {
            String[] s = _v.getModelNames();
            if (!canPrintModel()) throw new InterruptedException();
            while (_set)
                _lock.wait();
            System.out.println("Print model: " + s[_current]);
            _set = true;
            _lock.notifyAll();
        }
    }

    public boolean canPrintPrice() {
        return _current < _v.getModelsSize();
    }

    public boolean canPrintModel() {
        return (!_set && _current < _v.getModelsSize()) || (_set && _current < _v.getModelsSize() - 1);
    }
}
