package com.smarthome.decorator;

import com.smarthome.core.LightCapable;

/**
 * 颜色调节装饰器：为灯具动态增加颜色调节的附加行为。
 */
public class ColorDecorator extends DeviceDecorator {

    public ColorDecorator(LightCapable delegate) {
        super(delegate);
    }

    @Override
    public void setColor(String color) {
        System.out.println("[装饰器-调色] 为 " + getName() + " 启用颜色调节，目标颜色：" + color);
        super.setColor(color);
    }

    @Override
    public String getStatus() {
        return super.getStatus() + " [已增强：颜色调节]";
    }
}
