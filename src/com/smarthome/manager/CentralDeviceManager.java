package com.smarthome.manager;

import com.smarthome.core.DeviceComponent;
import com.smarthome.core.DeviceRegistry;
import com.smarthome.core.EventPublisher;
import com.smarthome.device.SensorDevice;
import com.smarthome.device.SmartDevice;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 中央设备管理器（单例）：负责设备注册、查询、初始化调度、状态检查与重启。
 * 场景、规则、通知等业务由各自模块承担，这里只做设备生命周期管理。
 */
public class CentralDeviceManager implements DeviceRegistry {

    private static volatile CentralDeviceManager instance;

    private final Map<String, DeviceComponent> components = new LinkedHashMap<String, DeviceComponent>();
    private final Map<String, DeviceFactory> factories = new LinkedHashMap<String, DeviceFactory>();
    private EventPublisher eventPublisher;

    private CentralDeviceManager() {
    }

    public static CentralDeviceManager getInstance() {
        if (instance == null) {
            synchronized (CentralDeviceManager.class) {
                if (instance == null) {
                    instance = new CentralDeviceManager();
                }
            }
        }
        return instance;
    }

    /** 注册系统内置的各类设备工厂。 */
    public void initDefaultFactories() {
        registerFactory(new LightFactory());
        registerFactory(new AirConditionerFactory());
        registerFactory(new SmartTvFactory());
        registerFactory(new CurtainFactory());
        registerFactory(new ExhaustFanFactory());
        registerFactory(new TemperatureSensorFactory());
        registerFactory(new HumiditySensorFactory());
        registerFactory(new SmokeSensorFactory());
        registerFactory(new SmartLockFactory());
        registerFactory(new AlarmFactory());
        System.out.println("[管理器] 已注册 " + factories.size() + " 类设备工厂");
    }

    public void registerFactory(DeviceFactory factory) {
        factories.put(factory.getType(), factory);
    }

    /** 注入事件发布器，注册传感器时自动设置，使传感器上报能够进入事件中心。 */
    public void setEventPublisher(EventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
        for (DeviceComponent component : components.values()) {
            if (component instanceof SensorDevice) {
                ((SensorDevice) component).setEventPublisher(eventPublisher);
            }
        }
    }

    @Override
    public void register(DeviceComponent component) {
        if (component == null) {
            return;
        }
        if (components.containsKey(component.getName())) {
            System.out.println("[管理器] 已存在同名组件 " + component.getName() + "，跳过重复注册");
            return;
        }
        components.put(component.getName(), component);
        if (component instanceof SensorDevice && eventPublisher != null) {
            ((SensorDevice) component).setEventPublisher(eventPublisher);
        }
        System.out.println("[管理器] 已注册：" + component.getName() + "（" + component.getType() + "）");
    }

    /** 通过工厂创建设备并执行模板方法定义的初始化流程。 */
    public SmartDevice createAndInit(String type, String name, String room) {
        DeviceFactory factory = factories.get(type);
        if (factory == null) {
            throw new IllegalArgumentException("未注册的设备类型：" + type);
        }
        SmartDevice device = factory.create(name, room);
        device.init(this);
        return device;
    }

    @Override
    public DeviceComponent get(String name) {
        return components.get(name);
    }

    @Override
    public List<DeviceComponent> getAll() {
        return new ArrayList<DeviceComponent>(components.values());
    }

    @Override
    public List<DeviceComponent> findByType(String type) {
        List<DeviceComponent> result = new ArrayList<DeviceComponent>();
        for (DeviceComponent component : components.values()) {
            if (component.getType().equals(type)) {
                result.add(component);
            }
        }
        return result;
    }

    public void checkStatus(String name) {
        DeviceComponent component = components.get(name);
        if (component == null) {
            System.out.println("[状态检查] 未找到组件：" + name);
            return;
        }
        System.out.println("[状态检查] " + component.getStatus());
    }

    public void checkAll() {
        for (DeviceComponent component : components.values()) {
            System.out.println("[状态检查] " + component.getStatus());
        }
    }

    public void restart(String name) {
        DeviceComponent component = components.get(name);
        if (component == null) {
            System.out.println("[重启] 未找到组件：" + name);
            return;
        }
        if (component instanceof SmartDevice) {
            ((SmartDevice) component).restart();
        } else {
            component.turnOff();
            component.turnOn();
            System.out.println("[重启] " + name + " 已重新初始化");
        }
    }

    public int size() {
        return components.size();
    }
}
