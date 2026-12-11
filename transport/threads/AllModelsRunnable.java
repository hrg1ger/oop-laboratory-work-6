package transport.threads;

public class AllModelsRunnable implements Runnable {
    private final LockSynchronizer _synchronizer;

    public AllModelsRunnable(LockSynchronizer synchronizer) {
        _synchronizer = synchronizer;
    }

    @Override
    public void run() {
        _synchronizer.printModels();
    }
}
