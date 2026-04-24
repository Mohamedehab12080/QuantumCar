package service;

import api.Engine;

public class MixedHybridEngine implements Engine {
    private ElectronicEngine electric = new ElectronicEngine();
    private GasolineEngine gas = new GasolineEngine();
    private int currentSpeed = 0;
    private boolean usingElectric = true;

    @Override
    public void increaseSpeed() {
        if (currentSpeed + 1 < 50) {
            electric.increaseSpeed();
            usingElectric = true;
        } else {
            if (usingElectric) {
                electric = new ElectronicEngine();
                usingElectric = false;
            }
            gas.increaseSpeed();
        }
        currentSpeed++;
    }

    @Override
    public void decreaseSpeed() {
        if (currentSpeed > 0) {
            if (currentSpeed - 1 < 50) {
                if (!usingElectric) {
                    gas.decreaseSpeed();
                    if (gas.getSpeed() == 0) {
                        usingElectric = true;
                        electric = new ElectronicEngine();
                    }
                } else {
                    electric.decreaseSpeed();
                }
            } else {
                gas.decreaseSpeed();
            }
            currentSpeed--;
        }
    }

    @Override
    public int getSpeed() {
        return currentSpeed;
    }

    @Override
    public String getType() {
        return "Mixed Hybrid Engine";
    }
}