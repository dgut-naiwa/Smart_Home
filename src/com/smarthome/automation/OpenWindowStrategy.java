package com.smarthome.automation;

/**
 * 处置策略一：开启窗户通风。
 */
public class OpenWindowStrategy implements SmokeStrategy {

    @Override
    public String getName() {
        return "开启窗户";
    }

    @Override
    public void handle(SmokeStrategyContext context, double smokeValue) {
        context.turnOnDevice("厨房窗户", "开启厨房窗户通风");
    }
}
