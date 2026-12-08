package com.smarthome.core;

/**
 * 事件抽象，观察者只依赖该接口，不依赖具体事件实现。
 */
public interface Event {

    String getType();

    String getSource();

    String getMessage();

    double getValue();

    long getTimestamp();
}
