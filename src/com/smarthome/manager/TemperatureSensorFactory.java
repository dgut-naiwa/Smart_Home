package com.smarthome.manager;

import com.smarthome.device.TemperatureSensor;
import com.smarthome.device.SmartDevice;

/**
 * 温度传感器工厂，创建 TemperatureSensor。
 */
public class TemperatureSensorFactory extends DeviceFactory {

    @Override
    public SmartDevice create(String name, String room) {
        return new TemperatureSensor(name, room);
    }

    @Override
    public String getType() {
        return "TEMPERATURE";
    }
}
