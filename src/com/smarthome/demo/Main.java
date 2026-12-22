package com.smarthome.demo;

import com.smarthome.adapter.ThirdPartyAcAdapter;
import com.smarthome.adapter.ThirdPartyLightAdapter;
import com.smarthome.automation.AutomationEngine;
import com.smarthome.automation.CommandAction;
import com.smarthome.automation.ExhaustFanStrategy;
import com.smarthome.automation.OpenWindowStrategy;
import com.smarthome.automation.RuleBuilder;
import com.smarthome.automation.SmokeCondition;
import com.smarthome.automation.SmokeResponsePolicy;
import com.smarthome.automation.SmokeStrategyAction;
import com.smarthome.automation.SmokeStrategyContext;
import com.smarthome.automation.TemperatureCondition;
import com.smarthome.automation.TimeCondition;
import com.smarthome.command.CommandInvoker;
import com.smarthome.command.SetTemperatureCommand;
import com.smarthome.command.TurnOffCommand;
import com.smarthome.command.TurnOnCommand;
import com.smarthome.control.SmartHomeFacade;
import com.smarthome.core.EventTypes;
import com.smarthome.core.LightCapable;
import com.smarthome.decorator.BrightnessFadeDecorator;
import com.smarthome.decorator.ColorDecorator;
import com.smarthome.device.AirConditioner;
import com.smarthome.device.Alarm;
import com.smarthome.device.Curtain;
import com.smarthome.device.ExhaustFan;
import com.smarthome.device.Light;
import com.smarthome.device.SmartLock;
import com.smarthome.device.SmartTV;
import com.smarthome.device.SmokeSensor;
import com.smarthome.device.TemperatureSensor;
import com.smarthome.event.AlarmObserver;
import com.smarthome.event.EventCenter;
import com.smarthome.event.UserClient;
import com.smarthome.group.DeviceGroup;
import com.smarthome.group.Room;
import com.smarthome.manager.CentralDeviceManager;
import com.smarthome.scene.BuiltInScenes;
import com.smarthome.scene.Scene;
import com.smarthome.scene.SceneManager;
import com.smarthome.thirdparty.ThirdPartyAirConditioner;
import com.smarthome.thirdparty.ThirdPartyLight;

/**
 * 综合演示入口：把设备管理、第三方接入、设备组、场景、通知、自动化规则与语音控制串联起来。
 */
public class Main {

    public static void main(String[] args) {
        new Main().run();
    }

    public void run() {
        System.out.println("============================================================");
        System.out.println("  智能家居控制系统 · 设计模式综合实训演示");
        System.out.println("============================================================");

        CentralDeviceManager manager = CentralDeviceManager.getInstance();
        manager.initDefaultFactories();
        EventCenter eventCenter = new EventCenter();
        manager.setEventPublisher(eventCenter);

        System.out.println("\n===== 场景 1：设备初始化与统一管理 =====");
        Light livingMain = (Light) manager.createAndInit("LIGHT", "客厅主灯", "客厅");
        Light livingAmbient = (Light) manager.createAndInit("LIGHT", "客厅氛围灯", "客厅");
        Light bedroomLight = (Light) manager.createAndInit("LIGHT", "卧室吸顶灯", "卧室");
        Light studyLight = (Light) manager.createAndInit("LIGHT", "书房台灯", "书房");
        AirConditioner livingAc = (AirConditioner) manager.createAndInit("AIR_CONDITIONER", "客厅空调", "客厅");
        AirConditioner bedroomAc = (AirConditioner) manager.createAndInit("AIR_CONDITIONER", "卧室空调", "卧室");
        SmartTV livingTv = (SmartTV) manager.createAndInit("TV", "客厅电视", "客厅");
        Curtain livingCurtain = (Curtain) manager.createAndInit("CURTAIN", "客厅窗帘", "客厅");
        Curtain bedroomCurtain = (Curtain) manager.createAndInit("CURTAIN", "卧室窗帘", "卧室");
        Curtain kitchenWindow = (Curtain) manager.createAndInit("CURTAIN", "厨房窗户", "厨房");
        TemperatureSensor tempSensor = (TemperatureSensor) manager.createAndInit("TEMPERATURE", "客厅温度传感器", "客厅");
        manager.createAndInit("HUMIDITY", "客厅湿度传感器", "客厅");
        SmokeSensor smokeSensor = (SmokeSensor) manager.createAndInit("SMOKE", "厨房烟雾传感器", "厨房");
        SmartLock doorLock = (SmartLock) manager.createAndInit("SMART_LOCK", "入户门锁", "玄关");
        Alarm alarm = (Alarm) manager.createAndInit("ALARM", "报警器", "客厅");
        ExhaustFan exhaustFan = (ExhaustFan) manager.createAndInit("EXHAUST_FAN", "厨房排风扇", "厨房");
        manager.checkStatus("客厅主灯");
        manager.restart("客厅主灯");

        System.out.println("\n===== 场景 2：第三方设备接入（适配器） =====");
        ThirdPartyLightAdapter thirdLight = new ThirdPartyLightAdapter("书房第三方灯", new ThirdPartyLight("VL-1001"));
        manager.register(thirdLight);
        ThirdPartyAcAdapter thirdAc = new ThirdPartyAcAdapter("书房第三方空调", new ThirdPartyAirConditioner("VAC-2002"));
        manager.register(thirdAc);
        thirdLight.turnOn();
        thirdLight.setBrightness(60);
        System.out.println(thirdLight.getStatus());
        thirdAc.turnOn();
        thirdAc.setTemperature(25.0);
        System.out.println(thirdAc.getStatus());

        System.out.println("\n===== 场景 3：房间与设备组统一控制（组合） =====");
        Room living = new Room("客厅");
        Room bedroom = new Room("卧室");
        Room study = new Room("书房");
        Room kitchen = new Room("厨房");
        manager.register(living);
        manager.register(bedroom);
        manager.register(study);
        manager.register(kitchen);
        DeviceGroup livingLights = new DeviceGroup("客厅灯光组");
        livingLights.add(livingMain);
        livingLights.add(livingAmbient);
        DeviceGroup bedroomLights = new DeviceGroup("卧室灯光组");
        bedroomLights.add(bedroomLight);
        DeviceGroup allLights = new DeviceGroup("全屋灯光组");
        allLights.add(livingLights);
        allLights.add(bedroomLights);
        allLights.add(studyLight);
        allLights.add(thirdLight);
        living.add(livingLights);
        living.add(livingAc);
        living.add(livingTv);
        living.add(livingCurtain);
        living.add(alarm);
        bedroom.add(bedroomLights);
        bedroom.add(bedroomAc);
        bedroom.add(bedroomCurtain);
        study.add(studyLight);
        study.add(thirdLight);
        study.add(thirdAc);
        kitchen.add(kitchenWindow);
        kitchen.add(smokeSensor);
        kitchen.add(exhaustFan);
        manager.register(livingLights);
        manager.register(bedroomLights);
        manager.register(allLights);
        allLights.turnOff();
        livingLights.turnOn();
        System.out.println("客厅灯光组状态：\n  " + livingLights.getStatus());
        allLights.turnOff();

        System.out.println("\n===== 场景 4：场景模式切换（命令） =====");
        CommandInvoker invoker = new CommandInvoker();
        SceneManager sceneManager = new SceneManager(manager, invoker);
        sceneManager.registerScene(BuiltInScenes.dayScene());
        sceneManager.registerScene(BuiltInScenes.sleepScene());
        sceneManager.registerScene(BuiltInScenes.awayScene());
        sceneManager.registerScene(BuiltInScenes.movieScene());
        sceneManager.applyScene("日间模式");
        sceneManager.applyScene("观影模式");
        System.out.println("切换后：" + livingMain.getStatus());

        System.out.println("\n===== 场景 5：场景复用（原型） =====");
        Scene bedroomMovie = sceneManager.cloneScene("观影模式", "卧室观影模式");
        bedroomMovie.removeAction("客厅主灯", Scene.ACTION_BRIGHTNESS);
        bedroomMovie.removeAction("客厅氛围灯", Scene.ACTION_BRIGHTNESS);
        bedroomMovie.overrideAction("卧室吸顶灯", Scene.ACTION_BRIGHTNESS, 20);
        bedroomMovie.overrideAction("卧室窗帘", Scene.ACTION_OFF, 0);
        System.out.println("新场景配置：" + bedroomMovie);
        sceneManager.applyScene("卧室观影模式", bedroom);

        System.out.println("\n===== 场景 6：设备功能动态增强（装饰器） =====");
        LightCapable enhanced = new ColorDecorator(new BrightnessFadeDecorator(livingMain));
        enhanced.turnOn();
        enhanced.setBrightness(30);
        enhanced.setColor("暖黄");
        System.out.println(enhanced.getStatus());

        System.out.println("\n===== 场景 7：设备状态监测与通知（观察者） =====");
        eventCenter.subscribe(new UserClient("小智App"));
        eventCenter.subscribe(new AlarmObserver(alarm));
        tempSensor.updateValue(30.5);
        tempSensor.updateValue(25.0);

        System.out.println("\n===== 场景 8：自动化规则与联动控制（策略 + 命令 + 建造者） =====");
        AutomationEngine engine = new AutomationEngine();
        engine.addRule(new RuleBuilder()
                .name("高温开启空调")
                .when(new TemperatureCondition(28.0))
                .then(new CommandAction(new TurnOnCommand(livingAc)))
                .then(new CommandAction(new SetTemperatureCommand(livingAc, 24.0)))
                .build());
        engine.addRule(new RuleBuilder()
                .name("20点关闭窗帘")
                .when(new TimeCondition(20))
                .then(new CommandAction(new TurnOffCommand(livingCurtain)))
                .then(new CommandAction(new TurnOffCommand(bedroomCurtain)))
                .build());
        eventCenter.subscribe(engine);
        System.out.println("--- 温度 29.5℃：应触发高温规则 ---");
        tempSensor.updateValue(29.5);
        System.out.println("客厅空调状态：" + livingAc.getStatus());
        System.out.println("--- 温度 26.0℃：不应触发规则 ---");
        tempSensor.updateValue(26.0);
        System.out.println("--- 时间到达 20:00：应关闭窗帘 ---");
        eventCenter.publish(EventTypes.TIME, "系统时钟", "时间到达 20:00", 20.0);
        System.out.println("客厅窗帘状态：" + livingCurtain.getStatus());

        System.out.println("\n===== 场景 9：烟雾联动与处置策略切换（策略） =====");
        SmokeStrategyContext smokeContext = new SmokeStrategyContext(manager);
        SmokeResponsePolicy policy = new SmokeResponsePolicy(smokeContext, new OpenWindowStrategy());
        engine.addRule(new RuleBuilder()
                .name("烟雾处置")
                .when(new SmokeCondition(0.5))
                .then(new SmokeStrategyAction(policy))
                .build());
        System.out.println("--- 烟雾浓度 0.9：报警并开启厨房窗户 ---");
        smokeSensor.updateValue(0.9);
        System.out.println("报警器状态：" + alarm.getStatus());
        System.out.println("厨房窗户状态：" + kitchenWindow.getStatus());
        System.out.println("--- 切换为排风扇策略后再次检测到烟雾 ---");
        policy.setStrategy(new ExhaustFanStrategy());
        smokeSensor.updateValue(0.8);
        System.out.println("厨房排风扇状态：" + exhaustFan.getStatus());

        System.out.println("\n===== 场景 10：语音指令控制（命令 + 外观） =====");
        SmartHomeFacade facade = new SmartHomeFacade(manager, sceneManager, invoker);
        facade.voiceCommand("关闭所有灯光");
        facade.voiceCommand("打开客厅主灯");
        facade.voiceCommand("把客厅主灯亮度调到40");
        facade.voiceCommand("把客厅空调温度调到26");
        facade.voiceCommand("切换到日间模式");
        facade.voiceCommand("关闭所有灯光");

        System.out.println("\n===== 场景 11：综合联动与命令撤销 =====");
        facade.switchScene("观影模式");
        System.out.println("客厅主灯：" + livingMain.getStatus());
        System.out.println("客厅空调：" + livingAc.getStatus());
        invoker.undoLast();
        System.out.println("撤销最后一个命令后客厅空调：" + livingAc.getStatus());
        System.out.println("门锁当前状态：" + doorLock.getStatus());

        System.out.println("\n============================================================");
        System.out.println("  演示结束，共管理组件 " + manager.size() + " 个");
        System.out.println("============================================================");
    }
}
