package com.smarthome.scene;

/**
 * 内置场景配置：日间、睡眠、离家、观影。
 */
public final class BuiltInScenes {

    private BuiltInScenes() {
    }

    public static Scene dayScene() {
        Scene scene = new Scene("日间模式");
        scene.addAction("客厅窗帘", Scene.ACTION_ON, 0);
        scene.addAction("客厅主灯", Scene.ACTION_OFF, 0);
        scene.addAction("客厅空调", Scene.ACTION_ON, 0);
        scene.addAction("客厅空调", Scene.ACTION_TEMPERATURE, 26);
        return scene;
    }

    public static Scene sleepScene() {
        Scene scene = new Scene("睡眠模式");
        scene.addAction("客厅主灯", Scene.ACTION_OFF, 0);
        scene.addAction("客厅电视", Scene.ACTION_OFF, 0);
        scene.addAction("客厅窗帘", Scene.ACTION_OFF, 0);
        scene.addAction("卧室窗帘", Scene.ACTION_OFF, 0);
        scene.addAction("卧室吸顶灯", Scene.ACTION_BRIGHTNESS, 15);
        scene.addAction("客厅空调", Scene.ACTION_ON, 0);
        scene.addAction("客厅空调", Scene.ACTION_TEMPERATURE, 27);
        return scene;
    }

    public static Scene awayScene() {
        Scene scene = new Scene("离家模式");
        scene.addAction("客厅主灯", Scene.ACTION_OFF, 0);
        scene.addAction("客厅氛围灯", Scene.ACTION_OFF, 0);
        scene.addAction("卧室吸顶灯", Scene.ACTION_OFF, 0);
        scene.addAction("书房台灯", Scene.ACTION_OFF, 0);
        scene.addAction("客厅电视", Scene.ACTION_OFF, 0);
        scene.addAction("客厅空调", Scene.ACTION_OFF, 0);
        scene.addAction("卧室空调", Scene.ACTION_OFF, 0);
        scene.addAction("入户门锁", Scene.ACTION_OFF, 0);
        return scene;
    }

    public static Scene movieScene() {
        Scene scene = new Scene("观影模式");
        scene.addAction("客厅主灯", Scene.ACTION_BRIGHTNESS, 10);
        scene.addAction("客厅氛围灯", Scene.ACTION_BRIGHTNESS, 35);
        scene.addAction("客厅窗帘", Scene.ACTION_OFF, 0);
        scene.addAction("客厅电视", Scene.ACTION_ON, 0);
        scene.addAction("客厅空调", Scene.ACTION_ON, 0);
        scene.addAction("客厅空调", Scene.ACTION_TEMPERATURE, 25);
        return scene;
    }
}
