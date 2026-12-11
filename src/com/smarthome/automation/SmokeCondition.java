package com.smarthome.automation;

import com.smarthome.core.Event;
import com.smarthome.core.EventTypes;

/**
 * 烟雾条件：烟雾浓度高于阈值时满足。
 */
public class SmokeCondition implements Condition {

    private final double threshold;

    public SmokeCondition(double threshold) {
        this.threshold = threshold;
    }

    @Override
    public boolean matches(Event event) {
        return EventTypes.SMOKE.equals(event.getType()) && event.getValue() > threshold;
    }

    @Override
    public String describe() {
        return "烟雾浓度高于 " + threshold;
    }
}
