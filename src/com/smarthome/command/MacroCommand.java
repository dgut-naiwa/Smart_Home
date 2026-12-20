package com.smarthome.command;

import com.smarthome.core.Command;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 宏命令：把多个命令组合成一个命令，用于场景联动和语音批量控制。
 */
public class MacroCommand implements Command {

    private final String description;
    private final List<Command> commands;

    public MacroCommand(String description, List<Command> commands) {
        this.description = description;
        this.commands = new ArrayList<Command>(commands);
    }

    @Override
    public void execute() {
        for (Command command : commands) {
            command.execute();
        }
    }

    @Override
    public void undo() {
        for (int i = commands.size() - 1; i >= 0; i--) {
            commands.get(i).undo();
        }
    }

    @Override
    public String getDescription() {
        return description + "（共 " + commands.size() + " 个动作）";
    }

    public List<Command> getCommands() {
        return Collections.unmodifiableList(commands);
    }
}
