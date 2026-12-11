package transport.threads;

public class ModelRunnable implements Runnable {
    private final VehicleSynchronizer _synchronizer;

    public ModelRunnable(VehicleSynchronizer synchronizer) {
        _synchronizer = synchronizer;
    }

    @Override
    public void run() {
        try {
            while (_synchronizer.canPrintModel()) {
                _synchronizer.printModel();
            }
        } catch (InterruptedException e) { }
    }
}
