package com.todoList.Controllers.Action;

import com.todoList.Exceptions.PageRoutingException;
import com.todoList.Repository.TaskRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class DeleteTaskAction implements Action{
    @Override
    public void execute (HttpServletRequest request, HttpServletResponse response, TaskRepository repository) throws ServletException, IOException {
        String id = request.getParameter("id");
        repository.deleteItem(id);
        request.setAttribute("tasks",repository);
        request.getSession().setAttribute("alertMsg", "Task deleted");
        try {
            response.sendRedirect(request.getContextPath() + "/tasks?action=list");
        } catch (IOException e) {
            throw new PageRoutingException("Error while redirecting to list");
        }
    }
}
