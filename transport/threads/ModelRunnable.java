package transport.threads;

public class ModelRunnable implements Runnable {
    private final VehicleSynchronizer _synchronizer;

    public ModelRunnable(VehicleSynchronizer synchronizer) {
        _synchronizer = synchronizer;
    }

    @Override
    public void run() {
        try {
            while (true) {
                _synchronizer.printModel();
            }
        } catch (InterruptedException e) { }
    }
}
