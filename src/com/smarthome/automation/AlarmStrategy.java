package com.smarthome.automation;

/**
 * 处置策略三：触发声光报警。
 */
public class AlarmStrategy implements SmokeStrategy {

    @Override
    public String getName() {
        return "触发声光报警";
    }

    @Override
    public void handle(SmokeStrategyContext context, double smokeValue) {
        context.turnOnDevice("报警器", "触发声光报警");
    }
}
