package com.todoList.Controllers;

import com.todoList.Controllers.Action.*;
import com.todoList.Exceptions.TaskDateParseException;
import com.todoList.Repository.TaskRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class TaskController extends HttpServlet {

    private  TaskRepository repository = new TaskRepository();
    private final Map<String, Action> actions = new HashMap<>();

    @Override
    public void init() {
        actions.put("list", new ListTaskAction());
        actions.put("save", new CreateTaskAction());
        actions.put("update", new UpdateTaskAction());
        actions.put("edit", new ShowEditTaskAction());
        actions.put("delete", new DeleteTaskAction());
        actions.put("changeStatus", new ChangeStatusAction());
        actions.put("info", new TaskInformationAction());
        actions.put("new", new ShowNewTaskAction());
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException{

        String actionName = request.getParameter("action");
        getServletContext().setAttribute("tasks", repository);

        Action action = actions.getOrDefault(actionName, new ListTaskAction());
        try {
            action.execute(request, response, repository);
        } catch (TaskDateParseException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}
