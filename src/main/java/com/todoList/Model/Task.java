package com.todoList.Model;

import com.todoList.Model.Status.StatusContext;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Getter
@Setter
public class Task {
    private String id;
    private String title;
    private String description;
    private Date date;
    private StatusContext status;

    public Task(String title, String description, Date date){
        this.id = UUID.randomUUID().toString();
        status = new StatusContext();
        this.title = title;
        this.description = description;
        this.date = date;
    }

    public void changeStatus(){
        status.changeStatus();
    }
}
