package com.smarthome.demo;

import com.smarthome.adapter.ThirdPartyAcAdapter;
import com.smarthome.adapter.ThirdPartyLightAdapter;
import com.smarthome.core.LightCapable;
import com.smarthome.decorator.BrightnessFadeDecorator;
import com.smarthome.decorator.ColorDecorator;
import com.smarthome.group.DeviceGroup;
import com.smarthome.group.Room;
import com.smarthome.thirdparty.ThirdPartyAirConditioner;
import com.smarthome.thirdparty.ThirdPartyLight;

/**
 * 接入与组织结构演示：第三方设备适配、房间与设备组、灯具装饰器。
 */
public class AccessGroupDemo {

    public static void main(String[] args) {
        new AccessGroupDemo().run();
    }

    public void run() {
        System.out.println("===== 第三方设备接入、设备组与装饰器 =====");

        System.out.println("--- 适配器：统一控制第三方设备 ---");
        ThirdPartyLight vendorLight = new ThirdPartyLight("VL-1001");
        ThirdPartyLightAdapter lightAdapter = new ThirdPartyLightAdapter("客厅第三方灯", vendorLight);
        ThirdPartyAirConditioner vendorAc = new ThirdPartyAirConditioner("VAC-2002");
        ThirdPartyAcAdapter acAdapter = new ThirdPartyAcAdapter("客厅第三方空调", vendorAc);
        lightAdapter.turnOn();
        lightAdapter.setBrightness(70);
        System.out.println(lightAdapter.getStatus());
        acAdapter.turnOn();
        acAdapter.setTemperature(24.0);
        System.out.println(acAdapter.getStatus());

        System.out.println("--- 组合：房间与嵌套设备组 ---");
        Room livingRoom = new Room("客厅");
        Room bedroom = new Room("卧室");
        DeviceGroup livingLights = new DeviceGroup("客厅灯光组");
        DemoLight mainLight = new DemoLight("客厅主灯");
        DemoLight ambientLight = new DemoLight("客厅氛围灯");
        livingLights.add(mainLight);
        livingLights.add(ambientLight);
        livingLights.add(lightAdapter);
        DeviceGroup bedroomLights = new DeviceGroup("卧室灯光组");
        bedroomLights.add(new DemoLight("卧室吸顶灯"));
        DeviceGroup allLights = new DeviceGroup("全屋灯光组");
        allLights.add(livingLights);
        allLights.add(bedroomLights);
        livingRoom.add(livingLights);
        livingRoom.add(acAdapter);
        bedroom.add(bedroomLights);
        System.out.println("客厅内查找卧室吸顶灯：" + (livingRoom.find("卧室吸顶灯") == null ? "未找到" : "找到"));
        allLights.turnOn();
        System.out.println(allLights.getStatus());
        livingRoom.turnOff();

        System.out.println("--- 装饰器：动态增强灯具功能 ---");
        LightCapable base = new DemoLight("书房台灯");
        LightCapable enhanced = new ColorDecorator(new BrightnessFadeDecorator(base));
        enhanced.turnOn();
        enhanced.setBrightness(35);
        enhanced.setColor("暖黄");
        System.out.println(enhanced.getStatus());
    }

    /**
     * 演示用简化灯具，避免依赖设备管理模块。
     */
    static class DemoLight implements LightCapable {

        private final String name;
        private boolean on;
        private int brightness = 80;
        private String color = "暖白";

        DemoLight(String name) {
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
            System.out.println("[演示灯] " + name + " 颜色调整为 " + color);
        }

        @Override
        public String getColor() {
            return color;
        }
    }
}
