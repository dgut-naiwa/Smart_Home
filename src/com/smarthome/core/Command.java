package com.smarthome.core;

/**
 * 命令接口，对应命令模式中的 Command。
 */
public interface Command {

    void execute();

    void undo();

    String getDescription();
}
