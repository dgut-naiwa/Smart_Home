package com.smarthome.event;

import com.smarthome.core.DeviceComponent;
import com.smarthome.core.Event;
import com.smarthome.core.EventTypes;
import com.smarthome.core.Observer;

/**
 * 报警器观察者：收到烟雾事件后联动报警器报警。
 */
public class AlarmObserver implements Observer {

    private final DeviceComponent alarm;

    public AlarmObserver(DeviceComponent alarm) {
        this.alarm = alarm;
    }

    @Override
    public void onEvent(Event event) {
        if (!EventTypes.SMOKE.equals(event.getType())) {
            return;
        }
        System.out.println("[报警器观察者] 收到烟雾事件，联动报警器");
        if (alarm != null) {
            alarm.turnOn();
        }
    }
}
