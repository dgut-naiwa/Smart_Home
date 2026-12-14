package com.smarthome.manager;

import com.smarthome.device.HumiditySensor;
import com.smarthome.device.SmartDevice;

/**
 * 湿度传感器工厂，创建 HumiditySensor。
 */
public class HumiditySensorFactory extends DeviceFactory {

    @Override
    public SmartDevice create(String name, String room) {
        return new HumiditySensor(name, room);
    }

    @Override
    public String getType() {
        return "HUMIDITY";
    }
}
