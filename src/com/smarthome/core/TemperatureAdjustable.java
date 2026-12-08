package com.smarthome.core;

/** 可调节目标温度的设备能力。 */
public interface TemperatureAdjustable extends DeviceComponent {

    void setTemperature(double temperature);

    double getTemperature();
}
