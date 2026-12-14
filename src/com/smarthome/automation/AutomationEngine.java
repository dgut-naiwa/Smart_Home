package com.smarthome.automation;

import com.smarthome.core.Event;
import com.smarthome.core.EventTypes;
import com.smarthome.core.Observer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 自动化规则引擎（观察者）：订阅事件，逐个检查规则条件，满足则执行动作。
 */
public class AutomationEngine implements Observer {

    private final List<Rule> rules = new ArrayList<Rule>();

    public void addRule(Rule rule) {
        rules.add(rule);
        System.out.println("[规则引擎] 已加载规则：" + rule.getName());
    }

    public boolean removeRule(String name) {
        Iterator<Rule> iterator = rules.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getName().equals(name)) {
                iterator.remove();
                System.out.println("[规则引擎] 已移除规则：" + name);
                return true;
            }
        }
        return false;
    }

    public Rule findRule(String name) {
        for (Rule rule : rules) {
            if (rule.getName().equals(name)) {
                return rule;
            }
        }
        return null;
    }

    public List<Rule> getRules() {
        return new ArrayList<Rule>(rules);
    }

    @Override
    public void onEvent(Event event) {
        boolean fired = false;
        for (Rule rule : new ArrayList<Rule>(rules)) {
            if (rule.matches(event)) {
                rule.fire(event);
                fired = true;
            }
        }
        if (!fired && (EventTypes.TEMPERATURE.equals(event.getType())
                || EventTypes.SMOKE.equals(event.getType())
                || EventTypes.TIME.equals(event.getType()))) {
            System.out.println("[规则引擎] 本次事件未满足任何规则条件，不执行动作");
        }
    }
}
