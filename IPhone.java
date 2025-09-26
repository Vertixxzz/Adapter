package com.example.charging;

public final class IPhone implements LightningDevice {
    private final String name;
    private boolean charging;

    public IPhone(String name) {
        this.name = name;
    }

    @Override
    public void acceptPower(int watts) {
        charging = watts > 0;
    }

    @Override
    public boolean isCharging() {
        return charging;
    }

    @Override
    public String model() {
        return name;
    }
}
