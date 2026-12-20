package com.smarthome.demo;

import com.smarthome.command.CommandInvoker;
import com.smarthome.core.DeviceComponent;
import com.smarthome.core.DeviceContainer;
import com.smarthome.core.DeviceRegistry;
import com.smarthome.core.LightCapable;
import com.smarthome.scene.BuiltInScenes;
import com.smarthome.scene.Scene;
import com.smarthome.scene.SceneManager;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 场景与控制演示：命令执行与撤销、场景切换、原型克隆场景并应用到房间。
 */
public class SceneDemo {

    public static void main(String[] args) {
        new SceneDemo().run();
    }

    public void run() {
        System.out.println("===== 命令、场景与场景复用 =====");
        StubLight mainLight = new StubLight("客厅主灯");
        StubLight ambientLight = new StubLight("客厅氛围灯");
        StubLight bedroomLight = new StubLight("卧室吸顶灯");
        SimpleRegistry registry = new SimpleRegistry();
        registry.add(mainLight);
        registry.add(ambientLight);
        registry.add(bedroomLight);

        CommandInvoker invoker = new CommandInvoker();
        SceneManager sceneManager = new SceneManager(registry, invoker);
        sceneManager.registerScene(BuiltInScenes.movieScene());

        System.out.println("--- 应用内置场景 ---");
        sceneManager.applyScene("观影模式");

        System.out.println("--- 原型模式：克隆场景并局部修改 ---");
        Scene bedroomMovie = sceneManager.cloneScene("观影模式", "卧室观影模式");
        bedroomMovie.removeAction("客厅氛围灯", Scene.ACTION_BRIGHTNESS);
        bedroomMovie.overrideAction("卧室吸顶灯", Scene.ACTION_BRIGHTNESS, 25);
        System.out.println("克隆后的场景：" + bedroomMovie);

        System.out.println("--- 把新场景应用到卧室 ---");
        SimpleRoom bedroom = new SimpleRoom("卧室");
        bedroom.add(bedroomLight);
        sceneManager.applyScene("卧室观影模式", bedroom);

        System.out.println("--- 命令撤销 ---");
        invoker.undoLast();
        System.out.println("卧室吸顶灯状态：" + bedroomLight.getStatus());
    }

    static class StubLight implements LightCapable {

        private final String name;
        private boolean on;
        private int brightness = 80;
        private String color = "暖白";

        StubLight(String name) {
            this.name = name;
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public String getType() {
            return "LIGHT";
        }

        @Override
        public void turnOn() {
            on = true;
            System.out.println("[演示灯] " + name + " 已打开");
        }

        @Override
        public void turnOff() {
            on = false;
            System.out.println("[演示灯] " + name + " 已关闭");
        }

        @Override
        public boolean isOn() {
            return on;
        }

        @Override
        public String getStatus() {
            return "灯具[" + name + "，状态=" + (on ? "开" : "关") + "，亮度=" + brightness + "%，颜色=" + color + "]";
        }

        @Override
        public void setBrightness(int brightness) {
            this.brightness = brightness;
            System.out.println("[演示灯] " + name + " 亮度调整为 " + brightness + "%");
        }

        @Override
        public int getBrightness() {
            return brightness;
        }

        @Override
        public void setColor(String color) {
            this.color = color;
        }

        @Override
        public String getColor() {
            return color;
        }
    }

    static class SimpleRegistry implements DeviceRegistry {

        private final Map<String, DeviceComponent> map = new LinkedHashMap<String, DeviceComponent>();

        void add(DeviceComponent component) {
            map.put(component.getName(), component);
        }

        @Override
        public void register(DeviceComponent component) {
            map.put(component.getName(), component);
        }

        @Override
        public DeviceComponent get(String name) {
            return map.get(name);
        }

        @Override
        public List<DeviceComponent> getAll() {
            return new ArrayList<DeviceComponent>(map.values());
        }

        @Override
        public List<DeviceComponent> findByType(String type) {
            List<DeviceComponent> result = new ArrayList<DeviceComponent>();
            for (DeviceComponent component : map.values()) {
                if (component.getType().equals(type)) {
                    result.add(component);
                }
            }
            return result;
        }
    }

    static class SimpleRoom implements DeviceContainer {

        private final String name;
        private final List<DeviceComponent> children = new ArrayList<DeviceComponent>();

        SimpleRoom(String name) {
            this.name = name;
        }

        void add(DeviceComponent component) {
            children.add(component);
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public String getType() {
            return "ROOM";
        }

        @Override
        public void turnOn() {
            for (DeviceComponent child : children) {
                child.turnOn();
            }
        }

        @Override
        public void turnOff() {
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
            return "房间[" + name + "]";
        }

        @Override
        public DeviceComponent find(String target) {
            for (DeviceComponent child : children) {
                if (child.getName().equals(target)) {
                    return child;
                }
            }
            return null;
        }
    }
}
