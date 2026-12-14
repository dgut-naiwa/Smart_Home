package com.smarthome.manager;

import com.smarthome.device.Light;
import com.smarthome.device.SmartDevice;

/**
 * 灯具工厂，创建 Light。
 */
public class LightFactory extends DeviceFactory {

    @Override
    public SmartDevice create(String name, String room) {
        return new Light(name, room);
    }

    @Override
    public String getType() {
        return "LIGHT";
    }
}
