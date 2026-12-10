package com.smarthome.device;

import com.smarthome.core.TemperatureAdjustable;

/**
 * 空调：支持开关与目标温度设置。
 */
public class AirConditioner extends SmartDevice implements TemperatureAdjustable {

    private double targetTemperature;

    public AirConditioner(String name, String room) {
        this(name, room, 26.0);
    }

    public AirConditioner(String name, String room, double targetTemperature) {
        super(name, "AIR_CONDITIONER", room);
        this.targetTemperature = targetTemperature;
    }

    @Override
    public void turnOn() {
        on = true;
        System.out.println("[设备] " + name + " 已开启制冷，目标温度 " + String.format("%.1f", targetTemperature) + "℃");
    }

    @Override
    public void turnOff() {
        on = false;
        System.out.println("[设备] " + name + " 已关闭");
    }

    @Override
    public void setTemperature(double temperature) {
        this.targetTemperature = temperature;
        System.out.println("[设备] " + name + " 目标温度设为 " + String.format("%.1f", temperature) + "℃");
    }

    @Override
    public double getTemperature() {
        return targetTemperature;
    }

    protected boolean selfCheck() {
        System.out.println("    " + name + " 压缩机与冷媒压力自检正常");
        return true;
    }

    protected void activate() {
        System.out.println("    " + name + " 进入待机状态，目标温度 " + String.format("%.1f", targetTemperature) + "℃");
    }

    @Override
    public String getStatus() {
        return "空调[" + name + "，状态=" + (on ? "开" : "关") + "，目标温度="
                + String.format("%.1f", targetTemperature) + "℃]";
    }
}
