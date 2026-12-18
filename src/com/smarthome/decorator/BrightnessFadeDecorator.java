package com.smarthome.decorator;

import com.smarthome.core.LightCapable;

/**
 * 亮度渐变装饰器：为灯具动态增加亮度渐变的附加行为。
 */
public class BrightnessFadeDecorator extends DeviceDecorator {

    public BrightnessFadeDecorator(LightCapable delegate) {
        super(delegate);
    }

    @Override
    public void setBrightness(int brightness) {
        System.out.println("[装饰器-渐变] " + getName() + " 亮度渐变：" + getBrightness() + "% -> " + brightness + "%");
        super.setBrightness(brightness);
    }

    @Override
    public String getStatus() {
        return super.getStatus() + " [已增强：亮度渐变]";
    }
}
