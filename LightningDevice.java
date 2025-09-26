package com.example.charging;

public interface LightningDevice {
    void acceptPower(int watts);
    boolean isCharging();
    String model();
}