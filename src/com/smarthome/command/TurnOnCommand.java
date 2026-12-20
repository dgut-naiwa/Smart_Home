package com.smarthome.command;

import com.smarthome.core.Command;
import com.smarthome.core.DeviceComponent;

/**
 * 开启设备的命令。
 */
public class TurnOnCommand implements Command {

    private final DeviceComponent target;

    public TurnOnCommand(DeviceComponent target) {
        this.target = target;
    }

    @Override
    public void execute() {
        target.turnOn();
    }

    @Override
    public void undo() {
        target.turnOff();
    }

    @Override
    public String getDescription() {
        return "打开 " + target.getName();
    }
}
