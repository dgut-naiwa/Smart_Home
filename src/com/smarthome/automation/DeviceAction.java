package com.smarthome.automation;

import com.smarthome.core.DeviceComponent;
import com.smarthome.core.Event;

/**
 * 设备动作：直接对设备执行开启或关闭。
 */
public class DeviceAction implements Action {

    private final DeviceComponent target;
    private final String operation;

    public DeviceAction(DeviceComponent target, String operation) {
        this.target = target;
        this.operation = operation;
    }

    @Override
    public void execute(Event event) {
        if ("ON".equals(operation)) {
            target.turnOn();
        } else {
            target.turnOff();
        }
    }

    @Override
    public String describe() {
        return ("ON".equals(operation) ? "打开 " : "关闭 ") + target.getName();
    }
}
