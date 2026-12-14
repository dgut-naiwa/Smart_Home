package com.smarthome.manager;

import com.smarthome.device.ExhaustFan;
import com.smarthome.device.SmartDevice;

/**
 * 排风扇工厂，创建 ExhaustFan。
 */
public class ExhaustFanFactory extends DeviceFactory {

    @Override
    public SmartDevice create(String name, String room) {
        return new ExhaustFan(name, room);
    }

    @Override
    public String getType() {
        return "EXHAUST_FAN";
    }
}
