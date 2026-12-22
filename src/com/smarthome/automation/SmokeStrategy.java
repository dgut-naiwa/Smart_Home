package com.smarthome.automation;

/**
 * 烟雾处置策略（策略模式中的 Strategy）。
 */
public interface SmokeStrategy {

    String getName();

    void handle(SmokeStrategyContext context, double smokeValue);
}
