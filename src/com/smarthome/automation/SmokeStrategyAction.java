package com.smarthome.automation;

import com.smarthome.core.Event;

/**
 * 策略动作：规则触发时按当前烟雾处置策略执行。
 */
public class SmokeStrategyAction implements Action {

    private final SmokeResponsePolicy policy;

    public SmokeStrategyAction(SmokeResponsePolicy policy) {
        this.policy = policy;
    }

    @Override
    public void execute(Event event) {
        policy.handle(event.getValue());
    }

    @Override
    public String describe() {
        return "按烟雾处置策略执行（当前策略：" + policy.getStrategy().getName() + "）";
    }
}
