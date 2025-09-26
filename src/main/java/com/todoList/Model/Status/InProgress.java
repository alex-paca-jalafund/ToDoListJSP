package com.todoList.Model.Status;

public class InProgress extends Status{
    public InProgress(){
        setStatus("In Progress");
    }
    @Override
    public void handleStatus(StatusContext statusContext) {
        statusContext.setCurrentStatus(new Done());
    }
}
