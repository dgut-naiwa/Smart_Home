package com.smarthome.adapter;

import com.smarthome.core.DeviceComponent;
import com.smarthome.core.TemperatureAdjustable;
import com.smarthome.thirdparty.ThirdPartyAirConditioner;

/**
 * 第三方空调适配器：把厂商的 start / stop / setCoolingTemp 接口转换为系统接口。
 */
public class ThirdPartyAcAdapter implements DeviceComponent, TemperatureAdjustable {

    private final String name;
    private final ThirdPartyAirConditioner vendorAc;

    public ThirdPartyAcAdapter(String name, ThirdPartyAirConditioner vendorAc) {
        this.name = name;
        this.vendorAc = vendorAc;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getType() {
        return "AIR_CONDITIONER";
    }

    @Override
    public void turnOn() {
        vendorAc.start();
    }

    @Override
    public void turnOff() {
        vendorAc.stop();
    }

    @Override
    public boolean isOn() {
        return vendorAc.isRunning();
    }

    @Override
    public void setTemperature(double temperature) {
        vendorAc.setCoolingTemp((int) Math.round(temperature));
    }

    @Override
    public double getTemperature() {
        return vendorAc.getCoolingTemp();
    }

    @Override
    public String getStatus() {
        return "第三方空调适配器[" + name + "，状态=" + (isOn() ? "开" : "关")
                + "，目标温度=" + vendorAc.getCoolingTemp() + "℃]";
    }
}
