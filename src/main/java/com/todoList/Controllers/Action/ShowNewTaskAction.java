package com.todoList.Controllers.Action;

import com.todoList.Exceptions.PageRoutingException;
import com.todoList.Repository.TaskRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class ShowNewTaskAction implements Action {

    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response, TaskRepository repository) throws ServletException, IOException {
        try {
            request.getRequestDispatcher("/views/new.jsp").forward(request, response);
        } catch (IOException e) {
            throw new PageRoutingException("Error while redirecting to list");
        }
    }
}

