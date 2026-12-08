package com.smarthome.core;

import java.util.List;

/**
 * 设备注册表接口，由中央设备管理器实现，其他模块面向该接口编程。
 */
public interface DeviceRegistry {

    void register(DeviceComponent component);

    DeviceComponent get(String name);

    List<DeviceComponent> getAll();

    List<DeviceComponent> findByType(String type);
}
