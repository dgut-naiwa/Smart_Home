package com.smarthome.event;

import com.smarthome.core.Event;

/**
 * 设备事件：传感器读数、时间到达等消息的统一实现。
 */
public class DeviceEvent implements Event {

    private final String type;
    private final String source;
    private final String message;
    private final double value;
    private final long timestamp;

    public DeviceEvent(String type, String source, String message, double value) {
        this(type, source, message, value, System.currentTimeMillis());
    }

    public DeviceEvent(String type, String source, String message, double value, long timestamp) {
        this.type = type;
        this.source = source;
        this.message = message;
        this.value = value;
        this.timestamp = timestamp;
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public String getSource() {
        return source;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public double getValue() {
        return value;
    }

    @Override
    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "事件[" + type + "，来源=" + source + "，" + message + "，值=" + value + "]";
    }
}
