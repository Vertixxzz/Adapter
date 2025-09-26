package com.example.charging;

public interface UsbCDevice {
    void acceptPower(int watts);
    boolean isCharging();
    String model();
}