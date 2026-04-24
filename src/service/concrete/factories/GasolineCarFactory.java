package service.concrete.factories;

import api.factory.CarFactory;
import service.Car;
import service.GasolineEngine;

public class GasolineCarFactory implements CarFactory {

    @Override
    public Car createCar() {
        return new Car(new GasolineEngine());
    }
}
