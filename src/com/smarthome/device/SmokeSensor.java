package com.smarthome.device;

import com.smarthome.core.EventTypes;

/**
 * 烟雾传感器。
 */
public class SmokeSensor extends SensorDevice {

    public SmokeSensor(String name, String room) {
        this(name, room, 0.1);
    }

    public SmokeSensor(String name, String room, double initialValue) {
        super(name, "SMOKE", room, initialValue, "mg/m3");
    }

    protected String getEventType() {
        return EventTypes.SMOKE;
    }
}
