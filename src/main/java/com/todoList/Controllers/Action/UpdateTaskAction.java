package com.todoList.Controllers.Action;

import com.todoList.Exceptions.PageRoutingException;
import com.todoList.Exceptions.TaskDateParseException;
import com.todoList.Exceptions.TaskEmptyItem;
import com.todoList.Exceptions.TaskNullValue;
import com.todoList.Model.Status.Done;
import com.todoList.Model.Status.StatusContext;
import com.todoList.Model.Task;
import com.todoList.Repository.TaskRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UpdateTaskAction implements Action {
    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response, TaskRepository repository) throws TaskDateParseException, PageRoutingException {
        Logger logger = Logger.getAnonymousLogger();

        String id = request.getParameter("id");
        Task task = repository.getById(id);
        String dateStr = request.getParameter("date");
        String status = request.getParameter("status");
        System.out.println("El updated status:" + status);
        if (task != null) {
            task.setTitle(request.getParameter("title"));
            task.setDescription(request.getParameter("description"));
            try{
                if(dateStr!= null && !dateStr.isEmpty()){
                    Date date = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
                    task.setDate(date);
                }

                if(status!= null || !status.isEmpty()){
                    if(status.equals("done")){
                        StatusContext done = new StatusContext();
                        done.setCurrentStatus(new Done());
                        task.setStatus(done);
                    }else{
                        if(status.equals("pending")){
                            task.setStatus(new StatusContext());
                        }
                    }
                }
            }catch (TaskEmptyItem | TaskNullValue e){
                logger.log(Level.SEVERE, "an exception was thrown", e);
            } catch (ParseException e){
                throw new TaskDateParseException("Invalid Date Format", e.getErrorOffset());
            }

            repository.updateItem(task);
            request.getSession().setAttribute("alertMsg", "Task updated");

        }
        try {
            response.sendRedirect(request.getContextPath() + "/tasks?action=list");
        } catch (IOException e) {
            throw new PageRoutingException("Error while redirecting to list");
        }
    }
}
