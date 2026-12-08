package com.smarthome.core;

/**
 * 事件发布接口，传感器只依赖该接口，由事件中心实现。
 */
public interface EventPublisher {

    void publish(String type, String source, String message, double value);
}
