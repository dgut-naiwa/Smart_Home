package com.smarthome.automation;

import java.util.ArrayList;
import java.util.List;

/**
 * 规则建造者（建造者模式）：链式组装规则，便于新增和调整自动化规则。
 */
public class RuleBuilder {

    private String name;
    private Condition condition;
    private final List<Action> actions = new ArrayList<Action>();
    private boolean enabled = true;

    public RuleBuilder name(String name) {
        this.name = name;
        return this;
    }

    public RuleBuilder when(Condition condition) {
        this.condition = condition;
        return this;
    }

    public RuleBuilder then(Action action) {
        this.actions.add(action);
        return this;
    }

    public RuleBuilder enabled(boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public Rule build() {
        if (name == null || condition == null || actions.isEmpty()) {
            throw new IllegalStateException("规则必须包含名称、条件与至少一个动作");
        }
        return new Rule(name, condition, actions, enabled);
    }
}
