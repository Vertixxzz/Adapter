package com.example.charging;

public final class Main {
    public static void main(String[] args) {
        LightningDevice iphone = new IPhone("iPhone 15");
        LightningCharger nativeCharger = new LightningWallCharger();
        nativeCharger.charge(iphone, 20);
        System.out.println(iphone.model() + " charging: " + iphone.isCharging());

        UsbCPowerUnit usbCPower = new UsbCPowerUnit();
        LightningCharger adapter = new LightningToUsbCAdapter(usbCPower);
        LightningDevice anotherIphone = new IPhone("iPhone SE");
        adapter.charge(anotherIphone, 18);
        System.out.println(anotherIphone.model() + " charging via adapter: " + anotherIphone.isCharging());
    }
}
