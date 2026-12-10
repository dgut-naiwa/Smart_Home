package com.smarthome.device;

/**
 * 电动窗帘：支持开关（全开/全关）与开合度调节。
 */
public class Curtain extends SmartDevice {

    private int openPercent;

    public Curtain(String name, String room) {
        this(name, room, 0);
    }

    public Curtain(String name, String room, int openPercent) {
        super(name, "CURTAIN", room);
        this.openPercent = openPercent;
    }

    @Override
    public void turnOn() {
        openPercent = 100;
        on = true;
        System.out.println("[设备] " + name + " 打开至 100%");
    }

    @Override
    public void turnOff() {
        openPercent = 0;
        on = false;
        System.out.println("[设备] " + name + " 关闭至 0%");
    }

    public void setOpenPercent(int percent) {
        this.openPercent = Math.max(0, Math.min(100, percent));
        this.on = this.openPercent > 0;
        System.out.println("[设备] " + name + " 开合度调整为 " + this.openPercent + "%");
    }

    public int getOpenPercent() {
        return openPercent;
    }

    @Override
    public boolean isOn() {
        return openPercent > 0;
    }

    protected boolean selfCheck() {
        System.out.println("    " + name + " 电机与限位开关自检正常");
        return true;
    }

    protected void activate() {
        System.out.println("    " + name + " 进入待命状态，当前开合度 " + openPercent + "%");
    }

    @Override
    public String getStatus() {
        return "电动窗帘[" + name + "，开合度=" + openPercent + "%]";
    }
}
