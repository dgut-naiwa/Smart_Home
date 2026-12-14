package com.smarthome.manager;

import com.smarthome.device.SmartLock;
import com.smarthome.device.SmartDevice;

/**
 * 智能门锁工厂，创建 SmartLock。
 */
public class SmartLockFactory extends DeviceFactory {

    @Override
    public SmartDevice create(String name, String room) {
        return new SmartLock(name, room);
    }

    @Override
    public String getType() {
        return "SMART_LOCK";
    }
}
