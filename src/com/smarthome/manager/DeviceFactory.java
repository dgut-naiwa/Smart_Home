package com.smarthome.manager;

import com.smarthome.device.SmartDevice;

/**
 * 设备工厂抽象类，对应工厂方法模式中的 Creator。
 */
public abstract class DeviceFactory {

    public abstract SmartDevice create(String name, String room);

    public abstract String getType();
}
