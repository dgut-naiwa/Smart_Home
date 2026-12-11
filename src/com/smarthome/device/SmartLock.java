package com.smarthome.device;

/**
 * 智能门锁：turnOn 表示解锁，turnOff 表示上锁。
 */
public class SmartLock extends SmartDevice {

    private boolean locked;

    public SmartLock(String name, String room) {
        super(name, "SMART_LOCK", room);
        this.locked = true;
    }

    @Override
    public void turnOn() {
        locked = false;
        on = true;
        System.out.println("[设备] " + name + " 已解锁");
    }

    @Override
    public void turnOff() {
        locked = true;
        on = false;
        System.out.println("[设备] " + name + " 已上锁");
    }

    public boolean isLocked() {
        return locked;
    }

    protected boolean selfCheck() {
        System.out.println("    " + name + " 锁芯与电量自检正常");
        return true;
    }

    protected void activate() {
        System.out.println("    " + name + " 进入布防状态，当前" + (locked ? "已上锁" : "已解锁"));
    }

    @Override
    public boolean isOn() {
        return !locked;
    }

    @Override
    public String getStatus() {
        return "智能门锁[" + name + "，状态=" + (locked ? "已上锁" : "已解锁") + "]";
    }
}
