package service.concrete.factories;

import api.factory.CarFactory;
import service.Car;
import service.ElectronicEngine;

public class ElectricCarFactory implements CarFactory {

    @Override
    public Car createCar() {
        return new Car(new ElectronicEngine());
    }
}