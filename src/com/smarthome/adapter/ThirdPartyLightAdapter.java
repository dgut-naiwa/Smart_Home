package com.smarthome.adapter;

import com.smarthome.core.LightCapable;
import com.smarthome.thirdparty.ThirdPartyLight;

/**
 * 第三方灯具适配器：把厂商的 powerOn / setLevel 接口转换为系统的 LightCapable 接口。
 */
public class ThirdPartyLightAdapter implements LightCapable {

    private final String name;
    private final ThirdPartyLight vendorLight;
    private String color = "暖白";

    public ThirdPartyLightAdapter(String name, ThirdPartyLight vendorLight) {
        this.name = name;
        this.vendorLight = vendorLight;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getType() {
        return "LIGHT";
    }

    @Override
    public void turnOn() {
        vendorLight.powerOn();
    }

    @Override
    public void turnOff() {
        vendorLight.powerOff();
    }

    @Override
    public boolean isOn() {
        return vendorLight.isPowered();
    }

    @Override
    public void setBrightness(int brightness) {
        vendorLight.setLevel(brightness);
    }

    @Override
    public int getBrightness() {
        return vendorLight.getLevel();
    }

    @Override
    public void setColor(String color) {
        this.color = color;
        System.out.println("[适配器] " + name + " 颜色调整为 " + color);
    }

    @Override
    public String getColor() {
        return color;
    }

    @Override
    public String getStatus() {
        return "第三方灯具适配器[" + name + "，状态=" + (isOn() ? "开" : "关")
                + "，亮度=" + vendorLight.getLevel() + "%，颜色=" + color + "]";
    }
}
