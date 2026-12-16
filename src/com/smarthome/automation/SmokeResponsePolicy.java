package com.smarthome.automation;

/**
 * 烟雾处置策略的持有者，支持在运行时切换不同策略。
 */
public class SmokeResponsePolicy {

    private final SmokeStrategyContext context;
    private SmokeStrategy strategy;

    public SmokeResponsePolicy(SmokeStrategyContext context, SmokeStrategy strategy) {
        this.context = context;
        this.strategy = strategy;
    }

    public void setStrategy(SmokeStrategy strategy) {
        this.strategy = strategy;
        System.out.println("[策略切换] 烟雾处置策略切换为：" + strategy.getName());
    }

    public SmokeStrategy getStrategy() {
        return strategy;
    }

    public void handle(double smokeValue) {
        System.out.println("[烟雾处置] 当前策略：" + strategy.getName() + "，烟雾浓度 " + smokeValue);
        strategy.handle(context, smokeValue);
    }
}
