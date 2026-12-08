package com.smarthome.core;

/**
 * 观察者接口，对应观察者模式中的 Observer。
 */
public interface Observer {

    void onEvent(Event event);
}
