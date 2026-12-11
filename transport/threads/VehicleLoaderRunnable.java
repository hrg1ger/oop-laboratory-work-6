package transport.threads;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;

import transport.Car;
import transport.Vehicle;

public class VehicleLoaderRunnable implements Runnable {
    private final String _fileName;
    private final BlockingQueue<Vehicle> _queue;
    private final boolean _useAdd;

    public VehicleLoaderRunnable(String fileName, BlockingQueue<Vehicle> queue, boolean useAdd) {
        _fileName = fileName;
        _queue = queue;
        _useAdd = useAdd;
    }

    @Override
    public void run() {
        String mark;

        try (BufferedReader reader = new BufferedReader(new FileReader(_fileName))) {
            mark = reader.readLine().trim();
        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл " + _fileName + ": " + e.getMessage());
            return;
        }
        Vehicle vehicle = new Car(mark, 0);

        if (_useAdd) {
            _queue.add(vehicle);
        } else {
            try {
                _queue.put(vehicle);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println(Thread.currentThread().getName() + " положил в очередь: " + mark);
    }
}
