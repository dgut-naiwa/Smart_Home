package com.smarthome.automation;

/**
 * 处置策略二：启动排风扇排烟。
 */
public class ExhaustFanStrategy implements SmokeStrategy {

    @Override
    public String getName() {
        return "启动排风扇";
    }

    @Override
    public void handle(SmokeStrategyContext context, double smokeValue) {
        context.turnOnDevice("厨房排风扇", "启动厨房排风扇排烟");
    }
}
