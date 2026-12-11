package transport.threads;

import transport.Vehicle;

public class PriceThread extends Thread {
    private final Vehicle _vehicle;

    public PriceThread(Vehicle vehicle) {
        _vehicle = vehicle;
    }

    @Override
    public void run() {
        double[] prices = _vehicle.getModelPrices();

        for (double price : prices) {
            System.out.println("Цена: " + price);
        }
    }
}
