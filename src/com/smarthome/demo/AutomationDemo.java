package com.smarthome.demo;

import com.smarthome.automation.Action;
import com.smarthome.automation.AlarmStrategy;
import com.smarthome.automation.AutomationEngine;
import com.smarthome.automation.Condition;
import com.smarthome.automation.DeviceAction;
import com.smarthome.automation.ExhaustFanStrategy;
import com.smarthome.automation.OpenWindowStrategy;
import com.smarthome.automation.RuleBuilder;
import com.smarthome.automation.SmokeResponsePolicy;
import com.smarthome.automation.SmokeStrategyContext;
import com.smarthome.automation.TemperatureCondition;
import com.smarthome.automation.TimeCondition;
import com.smarthome.core.DeviceComponent;
import com.smarthome.core.Event;
import com.smarthome.core.EventTypes;
import com.smarthome.event.AlarmObserver;
import com.smarthome.event.EventCenter;
import com.smarthome.event.UserClient;

/**
 * 监测与自动化演示：观察者通知、规则条件与动作、烟雾处置策略切换。
 */
public class AutomationDemo {

    public static void main(String[] args) {
        new AutomationDemo().run();
    }

    public void run() {
        System.out.println("===== 观察者通知、自动化规则与策略切换 =====");
        EventCenter center = new EventCenter();
        center.subscribe(new UserClient("小智App"));
        center.subscribe(new AlarmObserver(new StubDevice("报警器")));

        AutomationEngine engine = new AutomationEngine();
        engine.addRule(new RuleBuilder()
                .name("高温开启空调")
                .when(new TemperatureCondition(28.0))
                .then(new DeviceAction(new StubDevice("客厅空调"), "ON"))
                .build());
        engine.addRule(new RuleBuilder()
                .name("20点关闭窗帘")
                .when(new TimeCondition(20))
                .then(new StubAction("关闭客厅窗帘"))
                .build());
        center.subscribe(engine);

        System.out.println("--- 温度 30.5℃ 满足规则 ---");
        center.publish(EventTypes.TEMPERATURE, "客厅温度传感器", "室内温度偏高：30.5℃", 30.5);
        System.out.println("--- 温度 25.0℃ 不满足规则 ---");
        center.publish(EventTypes.TEMPERATURE, "客厅温度传感器", "室内温度正常：25.0℃", 25.0);
        System.out.println("--- 20:00 触发关窗帘规则 ---");
        center.publish(EventTypes.TIME, "系统时钟", "时间到达 20:00", 20.0);
        System.out.println("--- 烟雾事件触发报警观察者 ---");
        center.publish(EventTypes.SMOKE, "厨房烟雾传感器", "检测到烟雾浓度异常：0.9", 0.9);

        System.out.println("--- 策略模式：切换烟雾处置方式 ---");
        SmokeResponsePolicy policy = new SmokeResponsePolicy(new StubSmokeContext(), new OpenWindowStrategy());
        policy.handle(0.9);
        policy.setStrategy(new ExhaustFanStrategy());
        policy.handle(0.9);
        policy.setStrategy(new AlarmStrategy());
        policy.handle(0.9);
    }

    static class StubDevice implements DeviceComponent {

        private final String name;
        private boolean on;

        StubDevice(String name) {
            this.name = name;
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public String getType() {
            return "STUB";
        }

        @Override
        public void turnOn() {
            on = true;
            System.out.println("[演示设备] " + name + " 已开启");
        }

        @Override
        public void turnOff() {
            on = false;
            System.out.println("[演示设备] " + name + " 已关闭");
        }

        @Override
        public boolean isOn() {
            return on;
        }

        @Override
        public String getStatus() {
            return "演示设备[" + name + "，状态=" + (on ? "开" : "关") + "]";
        }
    }

    static class StubAction implements Action {

        private final String description;

        StubAction(String description) {
            this.description = description;
        }

        @Override
        public void execute(Event event) {
            System.out.println("[演示动作] " + description);
        }

        @Override
        public String describe() {
            return description;
        }
    }

    static class StubSmokeContext extends SmokeStrategyContext {

        StubSmokeContext() {
            super(null);
        }

        @Override
        public void turnOnDevice(String name, String actionDescription) {
            System.out.println("  [策略] " + actionDescription + "（" + name + "）");
        }
    }
}
