package com.smarthome.command;

import com.smarthome.core.Command;
import com.smarthome.core.TemperatureAdjustable;

/**
 * 设置空调目标温度的命令，撤销时恢复原温度。
 */
public class SetTemperatureCommand implements Command {

    private final TemperatureAdjustable target;
    private final double temperature;
    private double previousTemperature;

    public SetTemperatureCommand(TemperatureAdjustable target, double temperature) {
        this.target = target;
        this.temperature = temperature;
    }

    @Override
    public void execute() {
        previousTemperature = target.getTemperature();
        target.setTemperature(temperature);
    }

    @Override
    public void undo() {
        target.setTemperature(previousTemperature);
    }

    @Override
    public String getDescription() {
        return "将 " + target.getName() + " 目标温度设为 " + String.format("%.1f", temperature) + "℃";
    }
}
