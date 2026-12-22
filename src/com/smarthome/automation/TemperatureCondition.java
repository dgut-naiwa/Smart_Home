package com.smarthome.automation;

import com.smarthome.core.Event;
import com.smarthome.core.EventTypes;

/**
 * 温度条件：温度读数高于阈值时满足。
 */
public class TemperatureCondition implements Condition {

    private final double threshold;

    public TemperatureCondition(double threshold) {
        this.threshold = threshold;
    }

    @Override
    public boolean matches(Event event) {
        return EventTypes.TEMPERATURE.equals(event.getType()) && event.getValue() > threshold;
    }

    @Override
    public String describe() {
        return "室内温度高于 " + threshold + "℃";
    }
}
