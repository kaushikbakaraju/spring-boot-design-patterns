package com.example.designpatterns.behavioral.command.implementation;

import com.example.designpatterns.behavioral.command.model.CommandHistory;

public interface TaskCommand {
    CommandHistory execute();
    CommandHistory undo();
    String getCommandType();
}
