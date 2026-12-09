package com.smarthome.device;

import com.smarthome.core.DeviceComponent;

/**
 * 智能设备抽象基类，保存名称、类型、房间和开关状态等公共属性。
 */
public abstract class SmartDevice implements DeviceComponent {

    protected final String name;
    protected final String type;
    protected String room;
    protected boolean on;
    protected boolean activated;

    protected SmartDevice(String name, String type, String room) {
        this.name = name;
        this.type = type;
        this.room = room;
    }

    /** 设备自检，由子类给出具体检查内容。 */
    protected abstract boolean selfCheck();

    /** 设备激活，由子类给出具体动作。 */
    protected abstract void activate();

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public boolean isActivated() {
        return activated;
    }

    public void restart() {
        System.out.println("[重启] " + name + " 开始重启");
        selfCheck();
        activate();
        System.out.println("[重启] " + name + " 重启完成");
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public boolean isOn() {
        return on;
    }
}
