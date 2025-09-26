package com.example.charging;

import java.util.Objects;

public final class LightningToUsbCAdapter implements LightningCharger {
    private final UsbCPowerUnit powerUnit;

    public LightningToUsbCAdapter(UsbCPowerUnit powerUnit) {
        this.powerUnit = Objects.requireNonNull(powerUnit);
    }

    @Override
    public void charge(LightningDevice device, int watts) {
        if (watts <= 0) return;
        powerUnit.supply(new UsbCProxy(device), watts);
    }

    private static final class UsbCProxy implements UsbCDevice {
        private final LightningDevice lightning;

        private UsbCProxy(LightningDevice lightning) {
            this.lightning = lightning;
        }

        @Override
        public void acceptPower(int watts) {
            lightning.acceptPower(watts);
        }

        @Override
        public boolean isCharging() {
            return lightning.isCharging();
        }

        @Override
        public String model() {
            return lightning.model();
        }
    }
}
