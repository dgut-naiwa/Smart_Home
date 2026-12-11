package com.smarthome.device;

import com.smarthome.core.EventTypes;

/**
 * 温度传感器。
 */
public class TemperatureSensor extends SensorDevice {

    public TemperatureSensor(String name, String room) {
        this(name, room, 25.0);
    }

    public TemperatureSensor(String name, String room, double initialValue) {
        super(name, "TEMPERATURE", room, initialValue, "℃");
    }

    protected String getEventType() {
        return EventTypes.TEMPERATURE;
    }
}
