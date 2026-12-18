package com.smarthome.thirdparty;

/**
 * 某厂商提供的第三方空调，控制接口与系统接口不一致，作为外部代码保持原样。
 */
public class ThirdPartyAirConditioner {

    private final String serial;
    private boolean running;
    private int targetTemp = 26;

    public ThirdPartyAirConditioner(String serial) {
        this.serial = serial;
    }

    public String getSerial() {
        return serial;
    }

    public void start() {
        running = true;
        System.out.println("[厂商空调 " + serial + "] start()");
    }

    public void stop() {
        running = false;
        System.out.println("[厂商空调 " + serial + "] stop()");
    }

    public boolean isRunning() {
        return running;
    }

    public void setCoolingTemp(int temp) {
        this.targetTemp = temp;
        System.out.println("[厂商空调 " + serial + "] setCoolingTemp(" + this.targetTemp + ")");
    }

    public int getCoolingTemp() {
        return targetTemp;
    }
}
