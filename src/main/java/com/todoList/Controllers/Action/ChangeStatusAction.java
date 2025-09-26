package com.todoList.Controllers.Action;

import com.todoList.Exceptions.PageRoutingException;
import com.todoList.Model.Task;
import com.todoList.Repository.TaskRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class ChangeStatusAction implements Action{
    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response, TaskRepository repository) throws PageRoutingException {
        String id = request.getParameter("id");
        Task task = repository.getById(id);
        if (task != null) {
            task.changeStatus();
            System.out.println("Task con status: " + task.getStatus());
        }
        try {
            response.sendRedirect(request.getContextPath() + "/tasks?action=list");
        } catch (IOException e) {
            throw new PageRoutingException("Error while redirecting to list");
        }
    }
}
