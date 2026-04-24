import api.factory.CarFactory;
import service.Car;
import service.ElectronicEngine;
import service.concrete.factories.ElectricCarFactory;
import service.concrete.factories.GasolineCarFactory;
import service.concrete.factories.HybridCarFactory;

public class Main {
    public static void main(String[] args) {

        CarFactory gasFactory = new GasolineCarFactory();
        Car gasCar = gasFactory.createCar();

        CarFactory electricFactory = new ElectricCarFactory();
        Car electricCar = electricFactory.createCar();

        CarFactory hybridFactory = new HybridCarFactory();
        Car hybridCar = hybridFactory.createCar();

        System.out.println("=== Gasoline Car ===");
        testCar(gasCar);

        System.out.println("\n=== Electric Car ===");
        testCar(electricCar);

        System.out.println("\n=== Hybrid Car ===");
        testCar(hybridCar);

        System.out.println("\n=== Engine Replacement ===");
        Car replaceableCar = new GasolineCarFactory().createCar();
        replaceableCar.start();
        replaceableCar.accelerate();
        replaceableCar.replaceEngine(new ElectronicEngine());
        replaceableCar.accelerate();
        replaceableCar.brake();
        replaceableCar.stop();
    }

    private static void testCar(Car car) {
        car.start();
        for (int i = 0; i < 5; i++) car.accelerate();
        for (int i = 0; i < 3; i++) car.brake();
        car.stop();
    }
}