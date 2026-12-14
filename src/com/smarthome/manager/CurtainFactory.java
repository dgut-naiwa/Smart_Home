package com.smarthome.manager;

import com.smarthome.device.Curtain;
import com.smarthome.device.SmartDevice;

/**
 * 电动窗帘工厂，创建 Curtain。
 */
public class CurtainFactory extends DeviceFactory {

    @Override
    public SmartDevice create(String name, String room) {
        return new Curtain(name, room);
    }

    @Override
    public String getType() {
        return "CURTAIN";
    }
}
