package com.smarthome.demo;

import com.smarthome.manager.CentralDeviceManager;

/**
 * 设备管理模块演示：设备初始化、注册、查询、状态检查与重启。
 */
public class DeviceDemo {

    public static void main(String[] args) {
        new DeviceDemo().run();
    }

    public void run() {
        System.out.println("===== 设备初始化、注册、查询与维护 =====");
        CentralDeviceManager manager = CentralDeviceManager.getInstance();
        manager.initDefaultFactories();

        manager.createAndInit("LIGHT", "客厅主灯", "客厅");
        manager.createAndInit("AIR_CONDITIONER", "客厅空调", "客厅");
        manager.createAndInit("TV", "客厅电视", "客厅");
        manager.createAndInit("CURTAIN", "客厅窗帘", "客厅");
        manager.createAndInit("TEMPERATURE", "客厅温度传感器", "客厅");
        manager.createAndInit("HUMIDITY", "客厅湿度传感器", "客厅");
        manager.createAndInit("SMOKE", "厨房烟雾传感器", "厨房");
        manager.createAndInit("SMART_LOCK", "入户门锁", "玄关");
        manager.createAndInit("ALARM", "报警器", "客厅");
        manager.createAndInit("EXHAUST_FAN", "厨房排风扇", "厨房");

        System.out.println("--- 查询设备 ---");
        System.out.println("灯具数量：" + manager.findByType("LIGHT").size()
                + "，组件总数：" + manager.getAll().size());
        manager.checkStatus("客厅主灯");
        manager.checkStatus("客厅空调");

        System.out.println("--- 重启设备 ---");
        manager.restart("客厅主灯");
        manager.checkStatus("客厅主灯");
    }
}
