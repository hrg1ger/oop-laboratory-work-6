package transport.threads;

public class PriceRunnable implements Runnable {
    private final VehicleSynchronizer _synchronizer;

    public PriceRunnable(VehicleSynchronizer synchronizer) {
        _synchronizer = synchronizer;
    }

    @Override
    public void run() {
        try {
            while (_synchronizer.canPrintPrice()) {
                _synchronizer.printPrice();
            }
        } catch (InterruptedException e) { }
    }
}
