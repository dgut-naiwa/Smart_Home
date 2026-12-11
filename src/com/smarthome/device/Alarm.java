package com.smarthome.device;

/**
 * 报警器：turnOn 触发声光报警，turnOff 解除报警。
 */
public class Alarm extends SmartDevice {

    public Alarm(String name, String room) {
        super(name, "ALARM", room);
    }

    @Override
    public void turnOn() {
        if (on) {
            System.out.println("[设备] " + name + " 持续报警中");
            return;
        }
        on = true;
        System.out.println("[设备] " + name + " 启动报警：蜂鸣器鸣响、指示灯闪烁");
    }

    @Override
    public void turnOff() {
        on = false;
        System.out.println("[设备] " + name + " 报警解除");
    }

    protected boolean selfCheck() {
        System.out.println("    " + name + " 蜂鸣器与指示灯自检正常");
        return true;
    }

    protected void activate() {
        System.out.println("    " + name + " 进入警戒状态");
    }

    @Override
    public String getStatus() {
        return "报警器[" + name + "，状态=" + (on ? "报警中" : "正常") + "]";
    }
}
