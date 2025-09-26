package com.todoList.Model.Status;

public class Pending extends Status{

    public Pending(){
        setStatus("Pending");
    }
    @Override
    public void handleStatus(StatusContext statusContext) {
        statusContext.setCurrentStatus(new InProgress());
    }
}
