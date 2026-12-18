package com.smarthome.group;

import com.smarthome.core.DeviceComponent;
import com.smarthome.core.DeviceContainer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 设备组（组合模式中的 Composite）：可包含单个设备，也可包含其他设备组。
 */
public class DeviceGroup implements DeviceContainer {

    protected final String name;
    protected final String type;
    protected final List<DeviceComponent> children = new ArrayList<DeviceComponent>();

    public DeviceGroup(String name) {
        this(name, "GROUP");
    }

    protected DeviceGroup(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public void add(DeviceComponent component) {
        children.add(component);
        System.out.println("[设备组] " + name + " 加入 " + component.getName());
    }

    public void remove(DeviceComponent component) {
        children.remove(component);
    }

    public List<DeviceComponent> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public void turnOn() {
        System.out.println("[设备组] " + name + " 执行统一开启（共 " + children.size() + " 个子项）");
        for (DeviceComponent child : children) {
            child.turnOn();
        }
    }

    @Override
    public void turnOff() {
        System.out.println("[设备组] " + name + " 执行统一关闭（共 " + children.size() + " 个子项）");
        for (DeviceComponent child : children) {
            child.turnOff();
        }
    }

    @Override
    public boolean isOn() {
        for (DeviceComponent child : children) {
            if (child.isOn()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String getStatus() {
        StringBuilder sb = new StringBuilder();
        sb.append("ROOM".equals(type) ? "房间" : "设备组").append("[").append(name)
                .append("，子项 ").append(children.size()).append(" 个]");
        for (DeviceComponent child : children) {
            sb.append("\n    - ").append(child.getStatus());
        }
        return sb.toString();
    }

    @Override
    public DeviceComponent find(String target) {
        if (name.equals(target)) {
            return this;
        }
        for (DeviceComponent child : children) {
            if (child.getName().equals(target)) {
                return child;
            }
            if (child instanceof DeviceContainer) {
                DeviceComponent found = ((DeviceContainer) child).find(target);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }
}
