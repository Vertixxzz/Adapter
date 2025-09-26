package com.example.charging;

public final class LightningWallCharger implements LightningCharger {
    @Override
    public void charge(LightningDevice device, int watts) {
        if (watts <= 0) return;
        device.acceptPower(watts);
    }
}
