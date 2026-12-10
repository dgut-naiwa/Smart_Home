package com.smarthome.device;

/**
 * 排风扇：支持开关与档位调节。
 */
public class ExhaustFan extends SmartDevice {

    private int level;

    public ExhaustFan(String name, String room) {
        this(name, room, 2);
    }

    public ExhaustFan(String name, String room, int level) {
        super(name, "EXHAUST_FAN", room);
        this.level = level;
    }

    @Override
    public void turnOn() {
        on = true;
        System.out.println("[设备] " + name + " 已启动，档位 " + level);
    }

    @Override
    public void turnOff() {
        on = false;
        System.out.println("[设备] " + name + " 已停止");
    }

    public void setLevel(int level) {
        this.level = Math.max(1, Math.min(3, level));
        System.out.println("[设备] " + name + " 档位调整为 " + this.level);
    }

    public int getLevel() {
        return level;
    }

    protected boolean selfCheck() {
        System.out.println("    " + name + " 电机与扇叶自检正常");
        return true;
    }

    protected void activate() {
        System.out.println("    " + name + " 进入待命状态，默认档位 " + level);
    }

    @Override
    public String getStatus() {
        return "排风扇[" + name + "，状态=" + (on ? "运行" : "停止") + "，档位=" + level + "]";
    }
}
