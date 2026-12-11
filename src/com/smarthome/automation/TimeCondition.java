package com.smarthome.automation;

import com.smarthome.core.Event;
import com.smarthome.core.EventTypes;

/**
 * 时间条件：时间事件的小时数等于设定值时满足。
 */
public class TimeCondition implements Condition {

    private final int hour;

    public TimeCondition(int hour) {
        this.hour = hour;
    }

    @Override
    public boolean matches(Event event) {
        return EventTypes.TIME.equals(event.getType()) && Math.abs(event.getValue() - hour) < 0.001;
    }

    @Override
    public String describe() {
        return String.format("时间到达 %02d:00", hour);
    }
}
