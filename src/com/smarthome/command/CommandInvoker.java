package com.smarthome.command;

import com.smarthome.core.Command;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 命令调用者：负责执行命令并记录历史，支持撤销最近一条命令。
 */
public class CommandInvoker {

    private final Deque<Command> history = new ArrayDeque<Command>();

    public void execute(Command command) {
        System.out.println("[命令] 执行：" + command.getDescription());
        command.execute();
        history.push(command);
    }

    public void undoLast() {
        if (history.isEmpty()) {
            System.out.println("[命令] 没有可撤销的命令");
            return;
        }
        Command command = history.pop();
        System.out.println("[命令] 撤销：" + command.getDescription());
        command.undo();
    }

    public int getHistorySize() {
        return history.size();
    }
}
