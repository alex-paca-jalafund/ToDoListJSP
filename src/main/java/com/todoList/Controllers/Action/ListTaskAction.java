package com.todoList.Controllers.Action;

import com.todoList.Exceptions.PageRoutingException;
import com.todoList.Repository.TaskRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;


public class ListTaskAction implements Action{
    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response, TaskRepository repository)
            throws IOException {
        request.setAttribute("tasks", repository.getAllItems());

        try {
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        } catch (IOException | ServletException e) {
            throw new PageRoutingException("Error while redirecting to list");
        }
    }

}
