package com.smarthome.scene;

import com.smarthome.command.CommandInvoker;
import com.smarthome.command.SetBrightnessCommand;
import com.smarthome.command.SetTemperatureCommand;
import com.smarthome.command.TurnOffCommand;
import com.smarthome.command.TurnOnCommand;
import com.smarthome.core.Command;
import com.smarthome.core.DeviceComponent;
import com.smarthome.core.DeviceContainer;
import com.smarthome.core.DeviceRegistry;
import com.smarthome.core.LightCapable;
import com.smarthome.core.TemperatureAdjustable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 场景管理器：登记场景、克隆场景，并把场景动作转换为命令后执行。
 */
public class SceneManager {

    private final Map<String, Scene> scenes = new LinkedHashMap<String, Scene>();
    private final DeviceRegistry registry;
    private final CommandInvoker invoker;

    public SceneManager(DeviceRegistry registry, CommandInvoker invoker) {
        this.registry = registry;
        this.invoker = invoker;
    }

    public void registerScene(Scene scene) {
        scenes.put(scene.getName(), scene);
        System.out.println("[场景] 已登记场景：" + scene.getName() + "（" + scene.getActions().size() + " 个动作）");
    }

    public Scene getScene(String name) {
        return scenes.get(name);
    }

    public List<Scene> getAllScenes() {
        return new ArrayList<Scene>(scenes.values());
    }

    /** 原型模式：基于已有场景克隆出新场景。 */
    public Scene cloneScene(String baseName, String newName) {
        Scene base = scenes.get(baseName);
        if (base == null) {
            throw new IllegalArgumentException("场景不存在：" + baseName);
        }
        Scene copy = base.clone();
        copy.setName(newName);
        scenes.put(newName, copy);
        System.out.println("[场景] 基于「" + baseName + "」克隆出新场景「" + newName + "」");
        return copy;
    }

    /** 应用场景到全部设备。 */
    public void applyScene(String sceneName) {
        applyScene(sceneName, null);
    }

    /** 应用场景到指定房间或设备组；scope 为 null 时在全部设备中查找。 */
    public void applyScene(String sceneName, DeviceComponent scope) {
        Scene scene = scenes.get(sceneName);
        if (scene == null) {
            System.out.println("[场景] 未找到场景：" + sceneName);
            return;
        }
        System.out.println("[场景] 切换到「" + sceneName + "」"
                + (scope == null ? "" : "，作用范围：" + scope.getName()));
        for (Scene.SceneAction action : scene.getActions()) {
            DeviceComponent target = resolve(action.getDeviceName(), scope);
            if (target == null) {
                System.out.println("  [跳过] 当前范围内没有设备：" + action.getDeviceName());
                continue;
            }
            Command command = buildCommand(target, action);
            if (command == null) {
                System.out.println("  [跳过] 设备不支持该动作：" + action);
                continue;
            }
            invoker.execute(command);
        }
    }

    private DeviceComponent resolve(String deviceName, DeviceComponent scope) {
        if (scope == null) {
            return registry.get(deviceName);
        }
        if (scope instanceof DeviceContainer) {
            return ((DeviceContainer) scope).find(deviceName);
        }
        return scope.getName().equals(deviceName) ? scope : null;
    }

    private Command buildCommand(DeviceComponent target, Scene.SceneAction action) {
        String type = action.getActionType();
        if (Scene.ACTION_ON.equals(type)) {
            return new TurnOnCommand(target);
        }
        if (Scene.ACTION_OFF.equals(type)) {
            return new TurnOffCommand(target);
        }
        if (Scene.ACTION_BRIGHTNESS.equals(type) && target instanceof LightCapable) {
            return new SetBrightnessCommand((LightCapable) target, (int) action.getValue());
        }
        if (Scene.ACTION_TEMPERATURE.equals(type) && target instanceof TemperatureAdjustable) {
            return new SetTemperatureCommand((TemperatureAdjustable) target, action.getValue());
        }
        return null;
    }
}
