package com.smarthome.automation;

import com.smarthome.core.Event;

/**
 * 组合条件：两个条件同时满足时才成立，用于扩展更复杂的规则。
 */
public class AndCondition implements Condition {

    private final Condition left;
    private final Condition right;

    public AndCondition(Condition left, Condition right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public boolean matches(Event event) {
        return left.matches(event) && right.matches(event);
    }

    @Override
    public String describe() {
        return left.describe() + " 且 " + right.describe();
    }
}
