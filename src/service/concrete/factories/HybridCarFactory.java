package service.concrete.factories;

import api.factory.CarFactory;
import service.Car;
import service.MixedHybridEngine;

public class HybridCarFactory implements CarFactory {
    @Override
    public Car createCar() {
        return new Car(new MixedHybridEngine());
    }
}
