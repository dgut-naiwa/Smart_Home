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

    /**
     * 模板方法：固定“自检 -> 注册 -> 激活”的初始化流程，具体步骤由子类实现。
     */
    public final void init(com.smarthome.core.DeviceRegistry registry) {
        System.out.println("[初始化] " + name + "：开始初始化");
        System.out.println("  1) 自检");
        if (!selfCheck()) {
            System.out.println("  自检未通过，" + name + " 放弃接入");
            return;
        }
        System.out.println("  2) 注册");
        registry.register(this);
        System.out.println("  3) 激活");
        activate();
        activated = true;
        System.out.println("[初始化] " + name + "：接入完成（房间：" + room + "）");
    }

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
