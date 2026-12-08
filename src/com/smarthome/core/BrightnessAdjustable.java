package com.smarthome.core;

/** 可调节亮度的设备能力。 */
public interface BrightnessAdjustable {

    void setBrightness(int brightness);

    int getBrightness();
}
