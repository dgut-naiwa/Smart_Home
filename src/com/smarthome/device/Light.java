package com.smarthome.device;

import com.smarthome.core.LightCapable;

/**
 * 智能灯具：支持开关、亮度调节与颜色调节。
 */
public class Light extends SmartDevice implements LightCapable {

    private int brightness;
    private String color;

    public Light(String name, String room) {
        this(name, room, 80, "暖白");
    }

    public Light(String name, String room, int brightness, String color) {
        super(name, "LIGHT", room);
        this.brightness = brightness;
        this.color = color;
    }

    @Override
    public void turnOn() {
        on = true;
        System.out.println("[设备] " + name + " 已打开（亮度 " + brightness + "%，颜色 " + color + "）");
    }

    @Override
    public void turnOff() {
        on = false;
        System.out.println("[设备] " + name + " 已关闭");
    }

    @Override
    public void setBrightness(int brightness) {
        if (brightness < 0) {
            brightness = 0;
        }
        if (brightness > 100) {
            brightness = 100;
        }
        this.brightness = brightness;
        System.out.println("[设备] " + name + " 亮度调整为 " + this.brightness + "%");
    }

    @Override
    public int getBrightness() {
        return brightness;
    }

    @Override
    public void setColor(String color) {
        this.color = color;
        System.out.println("[设备] " + name + " 颜色调整为 " + color);
    }

    @Override
    public String getColor() {
        return color;
    }

    protected boolean selfCheck() {
        System.out.println("    " + name + " 灯具电路与调光模块自检正常");
        return true;
    }

    protected void activate() {
        System.out.println("    " + name + " 进入待命状态，默认亮度 " + brightness + "%");
    }

    @Override
    public String getStatus() {
        return "灯具[" + name + "，状态=" + (on ? "开" : "关") + "，亮度=" + brightness + "%，颜色=" + color + "]";
    }
}
