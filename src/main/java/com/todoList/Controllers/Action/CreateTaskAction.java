package com.todoList.Controllers.Action;

import com.todoList.Exceptions.PageRoutingException;
import com.todoList.Exceptions.TaskDateParseException;
import com.todoList.Model.Status.Done;
import com.todoList.Model.Status.StatusContext;
import com.todoList.Model.Task;
import com.todoList.Repository.TaskRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CreateTaskAction implements Action{
    @Override
    public void execute (HttpServletRequest request, HttpServletResponse response, TaskRepository repository) throws IOException, ServletException, TaskDateParseException {
        String title = request.getParameter("title");
        String desc = request.getParameter("description");
        String dateStr = request.getParameter("date");
        String status = request.getParameter("status");
        Date date = new Date();

        try {
            if (dateStr != null && !dateStr.isEmpty()) {
                date = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
            }
        } catch (ParseException e) {
            throw new TaskDateParseException("Error while parsing date", e.getErrorOffset());
        }

        Task task = new Task(title, desc, date);

        if(status.equals("done")){
            StatusContext statusContext = new StatusContext();
            statusContext.setCurrentStatus(new Done());
            task.setStatus(statusContext);
        }

        repository.addItem(task);
        request.setAttribute("tasks", repository.getAllItems());
        request.getSession().setAttribute("alertMsg", "Task created");

        try {
            response.sendRedirect(request.getContextPath() + "/tasks?action=list");
        } catch (IOException e) {
            throw new PageRoutingException("Error while redirecting to list");
        }

    }
}
