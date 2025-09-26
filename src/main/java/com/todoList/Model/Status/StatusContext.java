package com.todoList.Model.Status;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StatusContext {
    Status currentStatus;

    public StatusContext(){
        currentStatus = new Pending();
    }

    public void changeStatus(){
        currentStatus.handleStatus(this);
    }
}
