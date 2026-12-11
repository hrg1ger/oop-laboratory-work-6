import java.util.concurrent.*;

import transport.*;
import transport.threads.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("=================================================");
        System.out.println("=================== ЗАДАНИЕ 1 ===================");
        System.out.println("=================================================");

        int size = 5000;

        Vehicle vehicle = new Car("Toyota", size);
        PriceThread priceThread = new PriceThread(vehicle);
        ModelThread modelThread = new ModelThread(vehicle);

        priceThread.setPriority(Thread.MAX_PRIORITY);
        modelThread.setPriority(Thread.MIN_PRIORITY);

        priceThread.start();
        modelThread.start();

//        System.out.println("=================================================");
//        System.out.println("=================== ЗАДАНИЕ 2 ===================");
//        System.out.println("=================================================");
//
//        int size = 10;
//        Vehicle vehicle = new Car("Toyota", size);
//        VehicleSynchronizer synchronizer = new VehicleSynchronizer(vehicle);
//
//        Thread modelThread = new Thread(new ModelRunnable(synchronizer));
//        Thread priceThread = new Thread(new PriceRunnable(synchronizer));
//
//        priceThread.setPriority(Thread.MAX_PRIORITY);
//        modelThread.setPriority(Thread.MIN_PRIORITY);
//
//        modelThread.start();
//        priceThread.start();

//        System.out.println("=================================================");
//        System.out.println("=================== ЗАДАНИЕ 3 ===================");
//        System.out.println("=================================================");
//
//        int size = 10;
//
//        Vehicle vehicle = new Car("Toyota", size);
//        LockSynchronizer synchronizer = new LockSynchronizer(vehicle);
//
//        Thread modelsThread = new Thread(new AllModelsRunnable(synchronizer));
//        Thread pricesThread = new Thread(new AllPricesRunnable(synchronizer));
//
//        pricesThread.setPriority(Thread.MAX_PRIORITY);
//        modelsThread.setPriority(Thread.MIN_PRIORITY);
//
//        pricesThread.start();
//        modelsThread.start();

//        System.out.println("=================================================");
//        System.out.println("=================== ЗАДАНИЕ 4 ===================");
//        System.out.println("=================================================");
//
//        long workMillis = 1000;
//
//        Vehicle[] vehicles = {
//                new Car("Toyota", 0),
//                new Motorcycle("Yamaha", 0),
//                new Moped("Honda", 0),
//                new Scooter("Vespa", 0),
//        };
//        ExecutorService pool = Executors.newFixedThreadPool(2);
//
//        for (Vehicle vehicle : vehicles) {
//            pool.execute(new MarkRunnable(vehicle, workMillis));
//        }
//        pool.shutdown();

//        System.out.println("=================================================");
//        System.out.println("=================== ЗАДАНИЕ 5 ===================");
//        System.out.println("=================================================");
//
//        int capacity = 4;
//        boolean useAdd = false;
//
//        String[] files = {
//                "marks/mark_1.txt",
//                "marks/mark_2.txt",
//                "marks/mark_3.txt",
//                "marks/mark_4.txt",
//                "marks/mark_5.txt"
//        };
//        BlockingQueue<Vehicle> queue = new ArrayBlockingQueue<>(capacity);
//
//        for (String file : files) {
//            new Thread(new VehicleLoaderRunnable(file, queue, useAdd)).start();
//        }
//        Thread.sleep(3000);
//
//        for (int i = 0; i < files.length; i++) {
//            Vehicle vehicle = queue.take();
//
//            System.out.println("Прочитано из очереди: " + vehicle.getMark());
//        }
    }
}