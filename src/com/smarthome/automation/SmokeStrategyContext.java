package com.smarthome.automation;

import com.smarthome.core.DeviceComponent;
import com.smarthome.core.DeviceRegistry;

/**
 * 策略执行上下文：为策略提供访问设备的入口。
 */
public class SmokeStrategyContext {

    private final DeviceRegistry registry;

    public SmokeStrategyContext(DeviceRegistry registry) {
        this.registry = registry;
    }

    public DeviceComponent find(String name) {
        return registry.get(name);
    }

    public void turnOnDevice(String name, String actionDescription) {
        DeviceComponent device = registry.get(name);
        if (device == null) {
            System.out.println("  [策略] 未找到设备：" + name);
            return;
        }
        System.out.println("  [策略] " + actionDescription);
        device.turnOn();
    }
}
