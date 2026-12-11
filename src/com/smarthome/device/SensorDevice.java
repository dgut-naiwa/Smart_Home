package com.smarthome.device;

import com.smarthome.core.EventPublisher;

/**
 * 传感器抽象基类：负责保存读数，并在读数变化时通过事件发布接口上报。
 */
public abstract class SensorDevice extends SmartDevice {

    protected double value;
    protected final String unit;
    private EventPublisher publisher;

    protected SensorDevice(String name, String type, String room, double initialValue, String unit) {
        super(name, type, room);
        this.value = initialValue;
        this.unit = unit;
    }

    public void setEventPublisher(EventPublisher publisher) {
        this.publisher = publisher;
    }

    public double getValue() {
        return value;
    }

    public String getReading() {
        return String.format("%.1f%s", value, unit);
    }

    /** 模拟传感器上报新读数，并发布事件。 */
    public void updateValue(double newValue) {
        this.value = newValue;
        System.out.println("[传感器] " + name + " 上报：" + getReading());
        if (publisher != null) {
            publisher.publish(getEventType(), name, name + " 读数 " + getReading(), newValue);
        }
    }

    protected abstract String getEventType();

    @Override
    public void turnOn() {
        System.out.println("[设备] " + name + " 是传感器，无需开启，始终在线");
    }

    @Override
    public void turnOff() {
        System.out.println("[设备] " + name + " 是传感器，不支持关闭");
    }

    @Override
    public boolean isOn() {
        return activated;
    }

    protected boolean selfCheck() {
        System.out.println("    " + name + " 探头自检正常，当前读数 " + getReading());
        return true;
    }

    protected void activate() {
        System.out.println("    " + name + " 开始持续采集数据");
    }

    @Override
    public String getStatus() {
        return "传感器[" + name + "，读数=" + getReading() + "，" + (activated ? "在线" : "离线") + "]";
    }
}
