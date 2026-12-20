package com.smarthome.command;

import com.smarthome.core.Command;
import com.smarthome.core.DeviceComponent;

/**
 * 关闭设备的命令。
 */
public class TurnOffCommand implements Command {

    private final DeviceComponent target;

    public TurnOffCommand(DeviceComponent target) {
        this.target = target;
    }

    @Override
    public void execute() {
        target.turnOff();
    }

    @Override
    public void undo() {
        target.turnOn();
    }

    @Override
    public String getDescription() {
        return "关闭 " + target.getName();
    }
}
