package com.smarthome.thirdparty;

/**
 * 某厂商提供的第三方灯具，控制接口与系统接口不一致，作为外部代码保持原样。
 */
public class ThirdPartyLight {

    private final String serial;
    private boolean powered;
    private int level = 60;

    public ThirdPartyLight(String serial) {
        this.serial = serial;
    }

    public String getSerial() {
        return serial;
    }

    public void powerOn() {
        powered = true;
        System.out.println("[厂商灯 " + serial + "] powerOn()");
    }

    public void powerOff() {
        powered = false;
        System.out.println("[厂商灯 " + serial + "] powerOff()");
    }

    public boolean isPowered() {
        return powered;
    }

    public void setLevel(int level) {
        this.level = Math.max(0, Math.min(100, level));
        System.out.println("[厂商灯 " + serial + "] setLevel(" + this.level + ")");
    }

    public int getLevel() {
        return level;
    }
}
