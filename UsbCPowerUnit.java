package com.example.charging;

public final class UsbCPowerUnit {
    public void supply(UsbCDevice device, int watts) {
        if (watts <= 0) return;
        device.acceptPower(watts);
    }
}