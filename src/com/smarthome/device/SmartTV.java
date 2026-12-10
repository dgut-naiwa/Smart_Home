package com.smarthome.device;

/**
 * 智能电视：支持开关与音量调节。
 */
public class SmartTV extends SmartDevice {

    private int volume;

    public SmartTV(String name, String room) {
        this(name, room, 20);
    }

    public SmartTV(String name, String room, int volume) {
        super(name, "TV", room);
        this.volume = volume;
    }

    @Override
    public void turnOn() {
        on = true;
        System.out.println("[设备] " + name + " 已开机，音量 " + volume);
    }

    @Override
    public void turnOff() {
        on = false;
        System.out.println("[设备] " + name + " 已关机");
    }

    public void setVolume(int volume) {
        this.volume = Math.max(0, Math.min(100, volume));
        System.out.println("[设备] " + name + " 音量调整为 " + this.volume);
    }

    public int getVolume() {
        return volume;
    }

    protected boolean selfCheck() {
        System.out.println("    " + name + " 屏幕与音响模块自检正常");
        return true;
    }

    protected void activate() {
        System.out.println("    " + name + " 进入待机状态，音量 " + volume);
    }

    @Override
    public String getStatus() {
        return "智能电视[" + name + "，状态=" + (on ? "开" : "关") + "，音量=" + volume + "]";
    }
}
