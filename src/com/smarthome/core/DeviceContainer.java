package com.smarthome.core;

/**
 * 可包含子组件的容器（组合模式中 Composite 的查找能力）。
 */
public interface DeviceContainer extends DeviceComponent {

    /** 在当前容器及其子容器中按名称查找组件，找不到返回 null。 */
    DeviceComponent find(String name);
}
