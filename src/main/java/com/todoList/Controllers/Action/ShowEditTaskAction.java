package com.todoList.Controllers.Action;

import com.todoList.Exceptions.PageRoutingException;
import com.todoList.Model.Task;
import com.todoList.Repository.TaskRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class ShowEditTaskAction implements Action {
    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response, TaskRepository repository) throws PageRoutingException {
        String id = request.getParameter("id");
        Task task = repository.getById(id);

        if (task != null) {
            request.setAttribute("task", task);
            try {
                request.getRequestDispatcher("/views/edit.jsp").forward(request, response);
            } catch (IOException | ServletException e) {
                throw new PageRoutingException("Error while redirecting to list");
            }
        }
    }
}
