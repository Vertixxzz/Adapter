Charging Adapter Implementation

Product and Domain
Chosen domain is phone charging.
The problem is that iPhone uses Lightning interface while modern chargers often use USB-C.
The task is to make them compatible without changing existing client code.

Design Pattern - Adapter
The Adapter pattern is used to translate between incompatible interfaces.

In this project:

Target: LightningCharger interface expected by client
Client: code that works only with LightningCharger
Adaptee: UsbCPowerUnit that works with UsbCDevice
Adapter: LightningToUsbCAdapter that wraps UsbCPowerUnit
Devices: IPhone (LightningDevice), AndroidPhone (UsbCDevice)

How Adapter works
When client calls charge on LightningCharger, the adapter creates a proxy that wraps a LightningDevice and makes it look like a UsbCDevice. 
UsbCPowerUnit supplies power to this proxy. In reality, the power is passed to the LightningDevice. 
Client code remains unchanged.

Clean Code principles applied
Meaningful names: clas and method names clearly reflect their purpose (isCharging, LightningToUsbCAdapter, supply).
Single Responsibility Principle: each class solves one problem only.
Small functions: all public methods are short and clear.
Dependency Injection: adapter gets UsbCPowerUnit through constructor, which improves testability.
No redundant comments: readability is achieved by naming and structure, not explanations.
Testability: JUnit tests cover native charging, adapter charging and edge case with zero watts.

Result
The project demonstrates how Adapter pattern allows reuse of existing UsbC charging infrastructure for Lightning devices. 
The implementation follows Clean Code principles and produces readable, maintainable and testable code.
