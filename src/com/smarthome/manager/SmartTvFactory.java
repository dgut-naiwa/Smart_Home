package com.smarthome.manager;

import com.smarthome.device.SmartTV;
import com.smarthome.device.SmartDevice;

/**
 * 智能电视工厂，创建 SmartTV。
 */
public class SmartTvFactory extends DeviceFactory {

    @Override
    public SmartDevice create(String name, String room) {
        return new SmartTV(name, room);
    }

    @Override
    public String getType() {
        return "TV";
    }
}
