package com.smarthome.command;

import com.smarthome.core.Command;
import com.smarthome.core.LightCapable;

/**
 * 设置灯具亮度的命令，撤销时恢复原亮度。
 */
public class SetBrightnessCommand implements Command {

    private final LightCapable target;
    private final int brightness;
    private int previousBrightness;

    public SetBrightnessCommand(LightCapable target, int brightness) {
        this.target = target;
        this.brightness = brightness;
    }

    @Override
    public void execute() {
        previousBrightness = target.getBrightness();
        target.setBrightness(brightness);
    }

    @Override
    public void undo() {
        target.setBrightness(previousBrightness);
    }

    @Override
    public String getDescription() {
        return "将 " + target.getName() + " 亮度设为 " + brightness + "%";
    }
}
