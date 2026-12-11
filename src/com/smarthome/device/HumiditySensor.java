package com.smarthome.device;

import com.smarthome.core.EventTypes;

/**
 * 湿度传感器。
 */
public class HumiditySensor extends SensorDevice {

    public HumiditySensor(String name, String room) {
        this(name, room, 50.0);
    }

    public HumiditySensor(String name, String room, double initialValue) {
        super(name, "HUMIDITY", room, initialValue, "%RH");
    }

    protected String getEventType() {
        return EventTypes.HUMIDITY;
    }
}
