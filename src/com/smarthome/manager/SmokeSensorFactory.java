package com.smarthome.manager;

import com.smarthome.device.SmokeSensor;
import com.smarthome.device.SmartDevice;

/**
 * 烟雾传感器工厂，创建 SmokeSensor。
 */
public class SmokeSensorFactory extends DeviceFactory {

    @Override
    public SmartDevice create(String name, String room) {
        return new SmokeSensor(name, room);
    }

    @Override
    public String getType() {
        return "SMOKE";
    }
}
