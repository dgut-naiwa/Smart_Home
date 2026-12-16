package com.smarthome.control;

import com.smarthome.command.CommandInvoker;
import com.smarthome.command.SetBrightnessCommand;
import com.smarthome.command.SetTemperatureCommand;
import com.smarthome.command.TurnOffCommand;
import com.smarthome.command.TurnOnCommand;
import com.smarthome.core.DeviceComponent;
import com.smarthome.core.DeviceRegistry;
import com.smarthome.core.LightCapable;
import com.smarthome.core.TemperatureAdjustable;
import com.smarthome.scene.SceneManager;

/**
 * 智能家居外观类：为客户端提供统一的操作入口，隐藏命令、场景与语音的调用细节。
 */
public class SmartHomeFacade {

    private final DeviceRegistry manager;
    private final SceneManager sceneManager;
    private final CommandInvoker invoker;
    private final VoiceController voiceController;

    public SmartHomeFacade(DeviceRegistry manager, SceneManager sceneManager, CommandInvoker invoker) {
        this.manager = manager;
        this.sceneManager = sceneManager;
        this.invoker = invoker;
        this.voiceController = new VoiceController(manager, invoker, sceneManager);
    }

    public void turnOn(String name) {
        DeviceComponent device = manager.get(name);
        if (device == null) {
            System.out.println("[外观] 未找到设备：" + name);
            return;
        }
        invoker.execute(new TurnOnCommand(device));
    }

    public void turnOff(String name) {
        DeviceComponent device = manager.get(name);
        if (device == null) {
            System.out.println("[外观] 未找到设备：" + name);
            return;
        }
        invoker.execute(new TurnOffCommand(device));
    }

    public void setBrightness(String name, int brightness) {
        DeviceComponent device = manager.get(name);
        if (device instanceof LightCapable) {
            invoker.execute(new SetBrightnessCommand((LightCapable) device, brightness));
        } else {
            System.out.println("[外观] 设备不支持亮度调节：" + name);
        }
    }

    public void setTemperature(String name, double temperature) {
        DeviceComponent device = manager.get(name);
        if (device instanceof TemperatureAdjustable) {
            invoker.execute(new SetTemperatureCommand((TemperatureAdjustable) device, temperature));
        } else {
            System.out.println("[外观] 设备不支持温度调节：" + name);
        }
    }

    public void switchScene(String sceneName) {
        sceneManager.applyScene(sceneName);
    }

    public void voiceCommand(String instruction) {
        voiceController.handle(instruction);
    }

    public void checkStatus(String name) {
        DeviceComponent device = manager.get(name);
        if (device == null) {
            System.out.println("[状态检查] 未找到设备：" + name);
            return;
        }
        System.out.println("[状态检查] " + device.getStatus());
    }
}
