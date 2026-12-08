package com.smarthome.core;

/**
 * 灯具能力接口：真实灯具、第三方灯具适配器和灯具装饰器都实现该接口，
 * 这样装饰器可以任意叠加在灯具之上。
 */
public interface LightCapable extends DeviceComponent, BrightnessAdjustable, ColorAdjustable {
}
