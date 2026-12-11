package com.smarthome.automation;

import com.smarthome.core.Event;

/**
 * 规则条件（策略模式中的 Strategy）：不同条件对事件是否满足给出不同判断。
 */
public interface Condition {

    boolean matches(Event event);

    String describe();
}
