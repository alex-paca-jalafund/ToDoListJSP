package com.todoList.Model.Status;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public abstract class Status {
    private String status;
    private Date date = new Date();

    public abstract void handleStatus(StatusContext statusContext);
}
