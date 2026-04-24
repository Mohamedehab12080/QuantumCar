package service;

import api.Engine;

public class Car {
    private Engine engine;
    private int speed = 0;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void start() {
        if (speed != 0) {
            System.out.println("Cannot start: Car is already moving.");
            return;
        }
        System.out.println("Car started.");
    }

    public void stop() {
        if (speed != 0) {
            System.out.println("Cannot stop: Speed is not zero.");
            return;
        }
        System.out.println("Car stopped.");
    }

    public void accelerate() {
        if (speed + 20 > 200) {
            System.out.println("Cannot exceed 200 km/h.");
            return;
        }
        for (int i = 0; i < 20; i++) {
            engine.increaseSpeed();
        }
        speed += 20;
        System.out.println("Accelerated to " + speed + " km/h. Engine speed: " + engine.getSpeed() + " (" + engine.getType() + ")");
    }

    public void brake() {
        if (speed - 20 < 0) {
            System.out.println("Cannot brake below 0 km/h.");
            return;
        }
        for (int i = 0; i < 20; i++) {
            engine.decreaseSpeed();
        }
        speed -= 20;
        System.out.println("Braked to " + speed + " km/h. Engine speed: " + engine.getSpeed() + " (" + engine.getType() + ")");
    }

    public void replaceEngine(Engine newEngine) {
        this.engine = newEngine;
        System.out.println("Engine replaced with: " + newEngine.getType());
    }
}