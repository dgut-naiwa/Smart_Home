package com.smarthome.event;

import com.smarthome.core.Event;
import com.smarthome.core.Observer;

/**
 * 用户客户端（观察者）：收到事件后向用户推送提醒。
 */
public class UserClient implements Observer {

    private final String name;

    public UserClient(String name) {
        this.name = name;
    }

    @Override
    public void onEvent(Event event) {
        System.out.println("[用户客户端 " + name + "] 收到通知：" + event.getMessage()
                + "（来源：" + event.getSource() + "）");
    }
}
