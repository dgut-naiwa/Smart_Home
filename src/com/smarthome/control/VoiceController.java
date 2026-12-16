package com.smarthome.control;

import com.smarthome.command.CommandInvoker;
import com.smarthome.command.MacroCommand;
import com.smarthome.command.SetBrightnessCommand;
import com.smarthome.command.SetTemperatureCommand;
import com.smarthome.command.TurnOffCommand;
import com.smarthome.command.TurnOnCommand;
import com.smarthome.core.Command;
import com.smarthome.core.DeviceComponent;
import com.smarthome.core.DeviceRegistry;
import com.smarthome.core.LightCapable;
import com.smarthome.core.TemperatureAdjustable;
import com.smarthome.scene.SceneManager;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 语音指令解析器：把自然语言指令转换为命令或场景切换。
 */
public class VoiceController {

    private final DeviceRegistry registry;
    private final CommandInvoker invoker;
    private final SceneManager sceneManager;

    public VoiceController(DeviceRegistry registry, CommandInvoker invoker, SceneManager sceneManager) {
        this.registry = registry;
        this.invoker = invoker;
        this.sceneManager = sceneManager;
    }

    public void handle(String instruction) {
        System.out.println("[语音] 收到指令：" + instruction);
        String text = instruction.trim();
        Matcher matcher;

        if (text.matches(".*(关闭|关掉)(所有|全部)灯光.*")) {
            controlAllLights(false);
            return;
        }
        if (text.matches(".*(打开|开启)(所有|全部)灯光.*")) {
            controlAllLights(true);
            return;
        }

        matcher = Pattern.compile("(?:切换到|打开|开启)(.+?)(?:模式|场景)").matcher(text);
        if (matcher.find()) {
            String sceneName = matcher.group(1);
            if (!sceneName.endsWith("模式")) {
                sceneName = sceneName + "模式";
            }
            sceneManager.applyScene(sceneName);
            return;
        }

        matcher = Pattern.compile("把(.+?)(?:的)?亮度(?:调到|设为|设置为)(\\d+)").matcher(text);
        if (matcher.find()) {
            DeviceComponent device = registry.get(matcher.group(1));
            int value = Integer.parseInt(matcher.group(2));
            if (device instanceof LightCapable) {
                invoker.execute(new SetBrightnessCommand((LightCapable) device, value));
            } else {
                System.out.println("[语音] 未找到支持亮度调节的设备：" + matcher.group(1));
            }
            return;
        }

        matcher = Pattern.compile("把(.+?)(?:的)?温度(?:调到|设为|设置为)(\\d+(?:\\.\\d+)?)").matcher(text);
        if (matcher.find()) {
            DeviceComponent device = registry.get(matcher.group(1));
            double value = Double.parseDouble(matcher.group(2));
            if (device instanceof TemperatureAdjustable) {
                invoker.execute(new SetTemperatureCommand((TemperatureAdjustable) device, value));
            } else {
                System.out.println("[语音] 未找到支持温度调节的设备：" + matcher.group(1));
            }
            return;
        }

        if (text.startsWith("打开") || text.startsWith("开启")) {
            String name = text.substring(2).trim();
            DeviceComponent device = registry.get(name);
            if (device == null) {
                System.out.println("[语音] 未找到设备：" + name);
                return;
            }
            invoker.execute(new TurnOnCommand(device));
            return;
        }
        if (text.startsWith("关闭") || text.startsWith("关掉")) {
            String name = text.substring(2).trim();
            DeviceComponent device = registry.get(name);
            if (device == null) {
                System.out.println("[语音] 未找到设备：" + name);
                return;
            }
            invoker.execute(new TurnOffCommand(device));
            return;
        }

        System.out.println("[语音] 无法识别的指令：" + text);
    }

    private void controlAllLights(boolean on) {
        List<Command> commands = new ArrayList<Command>();
        for (DeviceComponent component : registry.findByType("LIGHT")) {
            commands.add(on ? new TurnOnCommand(component) : new TurnOffCommand(component));
        }
        if (commands.isEmpty()) {
            System.out.println("[语音] 当前没有可控制的灯具");
            return;
        }
        invoker.execute(new MacroCommand(on ? "打开所有灯光" : "关闭所有灯光", commands));
    }
}
