package com.smarthome.manager;

import com.smarthome.device.Alarm;
import com.smarthome.device.SmartDevice;

/**
 * 报警器工厂，创建 Alarm。
 */
public class AlarmFactory extends DeviceFactory {

    @Override
    public SmartDevice create(String name, String room) {
        return new Alarm(name, room);
    }

    @Override
    public String getType() {
        return "ALARM";
    }
}
