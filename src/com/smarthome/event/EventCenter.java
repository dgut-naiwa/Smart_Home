package com.smarthome.event;

import com.smarthome.core.Event;
import com.smarthome.core.EventPublisher;
import com.smarthome.core.Observer;

import java.util.ArrayList;
import java.util.List;

/**
 * 事件中心（观察者模式中的 Subject）：维护订阅者列表，收到事件后逐一通知。
 */
public class EventCenter implements EventPublisher {

    private final List<Observer> observers = new ArrayList<Observer>();

    public void subscribe(Observer observer) {
        observers.add(observer);
        System.out.println("[事件中心] 新增订阅者：" + observer.getClass().getSimpleName());
    }

    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    public List<Observer> getObservers() {
        return new ArrayList<Observer>(observers);
    }

    @Override
    public void publish(String type, String source, String message, double value) {
        DeviceEvent event = new DeviceEvent(type, source, message, value);
        System.out.println("[事件中心] 发布事件：" + event);
        for (Observer observer : new ArrayList<Observer>(observers)) {
            observer.onEvent(event);
        }
    }
}
