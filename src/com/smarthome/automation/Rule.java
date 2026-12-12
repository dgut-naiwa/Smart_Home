package com.smarthome.automation;

import com.smarthome.core.Event;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 自动化规则：一个条件加一组动作。
 */
public class Rule {

    private final String name;
    private final Condition condition;
    private final List<Action> actions;
    private boolean enabled;

    Rule(String name, Condition condition, List<Action> actions, boolean enabled) {
        this.name = name;
        this.condition = condition;
        this.actions = new ArrayList<Action>(actions);
        this.enabled = enabled;
    }

    public boolean matches(Event event) {
        return enabled && condition.matches(event);
    }

    public void fire(Event event) {
        System.out.println("[规则引擎] 规则「" + name + "」条件满足（" + condition.describe()
                + "），开始执行 " + actions.size() + " 个动作");
        for (Action action : actions) {
            System.out.println("  -> 执行动作：" + action.describe());
            action.execute(event);
        }
    }

    public String getName() {
        return name;
    }

    public Condition getCondition() {
        return condition;
    }

    public List<Action> getActions() {
        return Collections.unmodifiableList(actions);
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name).append("：").append(condition.describe()).append(" -> ");
        for (int i = 0; i < actions.size(); i++) {
            if (i > 0) {
                sb.append("，");
            }
            sb.append(actions.get(i).describe());
        }
        return sb.toString();
    }
}
