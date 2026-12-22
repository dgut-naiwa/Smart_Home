package com.smarthome.automation;

import com.smarthome.core.Command;
import com.smarthome.core.Event;

/**
 * 命令动作：把命令模式中的命令包装成规则动作。
 */
public class CommandAction implements Action {

    private final Command command;

    public CommandAction(Command command) {
        this.command = command;
    }

    @Override
    public void execute(Event event) {
        command.execute();
    }

    @Override
    public String describe() {
        return command.getDescription();
    }
}
