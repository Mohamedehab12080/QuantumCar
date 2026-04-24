package service;

import api.Engine;

public class ElectronicEngine implements Engine {
    private int speed = 0;

    @Override
    public void increaseSpeed() {
        speed++;
    }

    @Override
    public void decreaseSpeed() {
        if (speed > 0) speed--;
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public String getType() {
        return "Electronic Engine";
    }
}