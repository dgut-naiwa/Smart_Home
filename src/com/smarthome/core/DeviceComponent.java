package com.smarthome.core;

/**
 * 设备组件：单个设备、设备组、房间的统一抽象，对应组合模式中的 Component。
 */
public interface DeviceComponent {

    String getName();

    String getType();

    void turnOn();

    void turnOff();

    boolean isOn();

    String getStatus();
}
