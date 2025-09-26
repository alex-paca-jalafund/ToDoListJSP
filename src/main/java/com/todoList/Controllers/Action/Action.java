package com.todoList.Controllers.Action;

import com.todoList.Exceptions.TaskDateParseException;
import com.todoList.Repository.TaskRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public interface Action {
    void execute(HttpServletRequest request, HttpServletResponse response, TaskRepository repository) throws ServletException, IOException, TaskDateParseException;
}
