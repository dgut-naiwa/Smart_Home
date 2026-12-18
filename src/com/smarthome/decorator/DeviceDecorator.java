package com.smarthome.decorator;

import com.smarthome.core.LightCapable;

/**
 * 灯具装饰器抽象基类：实现与真实灯具相同的 LightCapable 接口，内部持有被装饰对象。
 */
public abstract class DeviceDecorator implements LightCapable {

    protected final LightCapable delegate;

    protected DeviceDecorator(LightCapable delegate) {
        this.delegate = delegate;
    }

    @Override
    public String getName() {
        return delegate.getName();
    }

    @Override
    public String getType() {
        return delegate.getType();
    }

    @Override
    public void turnOn() {
        delegate.turnOn();
    }

    @Override
    public void turnOff() {
        delegate.turnOff();
    }

    @Override
    public boolean isOn() {
        return delegate.isOn();
    }

    @Override
    public String getStatus() {
        return delegate.getStatus();
    }

    @Override
    public void setBrightness(int brightness) {
        delegate.setBrightness(brightness);
    }

    @Override
    public int getBrightness() {
        return delegate.getBrightness();
    }

    @Override
    public void setColor(String color) {
        delegate.setColor(color);
    }

    @Override
    public String getColor() {
        return delegate.getColor();
    }
}
