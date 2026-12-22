package com.smarthome.automation;

import com.smarthome.core.Event;

/**
 * 规则动作：条件满足后执行的操作，可以包装命令、设备操作或处置策略。
 */
public interface Action {

    void execute(Event event);

    String describe();
}
