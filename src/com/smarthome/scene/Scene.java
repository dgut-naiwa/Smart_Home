package com.smarthome.scene;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 场景（原型模式中的 Prototype）：保存一组设备动作，支持克隆后局部修改。
 */
public class Scene implements Cloneable {

    public static final String ACTION_ON = "ON";
    public static final String ACTION_OFF = "OFF";
    public static final String ACTION_BRIGHTNESS = "BRIGHTNESS";
    public static final String ACTION_TEMPERATURE = "TEMPERATURE";

    private String name;
    private final List<SceneAction> actions = new ArrayList<SceneAction>();

    public Scene(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<SceneAction> getActions() {
        return actions;
    }

    public void addAction(SceneAction action) {
        actions.add(action);
    }

    public void addAction(String deviceName, String actionType, double value) {
        actions.add(new SceneAction(deviceName, actionType, value));
    }

    /** 局部修改：覆盖已有动作的参数，没有则追加新动作。 */
    public void overrideAction(String deviceName, String actionType, double value) {
        for (SceneAction action : actions) {
            if (action.getDeviceName().equals(deviceName) && action.getActionType().equals(actionType)) {
                action.setValue(value);
                return;
            }
        }
        actions.add(new SceneAction(deviceName, actionType, value));
    }

    /** 删除指定设备的指定动作。 */
    public void removeAction(String deviceName, String actionType) {
        Iterator<SceneAction> iterator = actions.iterator();
        while (iterator.hasNext()) {
            SceneAction action = iterator.next();
            if (action.getDeviceName().equals(deviceName) && action.getActionType().equals(actionType)) {
                iterator.remove();
            }
        }
    }

    /** 原型模式：复制场景及其全部动作，动作对象也复制一份，避免互相影响。 */
    @Override
    public Scene clone() {
        Scene copy = new Scene(name);
        for (SceneAction action : actions) {
            copy.addAction(action.copy());
        }
        return copy;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name).append("：");
        for (int i = 0; i < actions.size(); i++) {
            if (i > 0) {
                sb.append("；");
            }
            sb.append(actions.get(i).toString());
        }
        return sb.toString();
    }

    /**
     * 场景中的单个动作：设备名 + 动作类型 + 参数。
     */
    public static class SceneAction {

        private final String deviceName;
        private final String actionType;
        private double value;

        public SceneAction(String deviceName, String actionType, double value) {
            this.deviceName = deviceName;
            this.actionType = actionType;
            this.value = value;
        }

        public String getDeviceName() {
            return deviceName;
        }

        public String getActionType() {
            return actionType;
        }

        public double getValue() {
            return value;
        }

        public void setValue(double value) {
            this.value = value;
        }

        public SceneAction copy() {
            return new SceneAction(deviceName, actionType, value);
        }

        @Override
        public String toString() {
            if (ACTION_BRIGHTNESS.equals(actionType)) {
                return deviceName + " 亮度设为 " + (int) value + "%";
            }
            if (ACTION_TEMPERATURE.equals(actionType)) {
                return deviceName + " 温度设为 " + value + "℃";
            }
            if (ACTION_ON.equals(actionType)) {
                return deviceName + " 打开";
            }
            if (ACTION_OFF.equals(actionType)) {
                return deviceName + " 关闭";
            }
            return deviceName + " " + actionType + " " + value;
        }
    }
}
