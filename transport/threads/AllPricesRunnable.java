package transport.threads;

public class AllPricesRunnable implements Runnable {
    private final LockSynchronizer _synchronizer;

    public AllPricesRunnable(LockSynchronizer synchronizer) {
        _synchronizer = synchronizer;
    }

    @Override
    public void run() {
        try {
            _synchronizer.printPrices();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
