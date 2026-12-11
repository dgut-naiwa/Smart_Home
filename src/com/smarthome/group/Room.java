package com.smarthome.group;

/**
 * 房间（组合模式中的 Composite）：本质上是带房间类型的设备组。
 */
public class Room extends DeviceGroup {

    public Room(String name) {
        super(name, "ROOM");
    }
}
