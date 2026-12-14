package com.smarthome.manager;

import com.smarthome.device.AirConditioner;
import com.smarthome.device.SmartDevice;

/**
 * 空调工厂，创建 AirConditioner。
 */
public class AirConditionerFactory extends DeviceFactory {

    @Override
    public SmartDevice create(String name, String room) {
        return new AirConditioner(name, room);
    }

    @Override
    public String getType() {
        return "AIR_CONDITIONER";
    }
}
