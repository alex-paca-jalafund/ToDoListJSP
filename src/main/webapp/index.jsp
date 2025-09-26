<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Date" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.todoList.Model.Task" %>
<%@ page import="com.todoList.Controllers.Action.*" %>
<%@ page import="java.text.SimpleDateFormat" %>


<%
response.setHeader("Cache-Control","no-cache"); //HTTP 1.1
response.setHeader("Pragma","no-cache"); //HTTP 1.0
response.setDateHeader ("Expires", 0);
//prevents caching at the proxy server
%>

<%
    List<Task> taskList = (List<Task>) request.getAttribute("tasks");
    if(taskList == null){
        taskList = new java.util.ArrayList<>();
    }
%>

<html>
<head>
    <%@ include file="views/header.jsp" %>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f4f4f9;
        }
        h2 {
            text-align: center;
            color: #333;
        }
        table {
            margin: auto;
            border-collapse: collapse;
            width: 80%;
            background-color: #fff;
            box-shadow: 0px 2px 5px rgba(0,0,0,0.2);
        }
        th, td {
            padding: 12px 15px;
            text-align: center;
            border-bottom: 1px solid #ddd;
        }
        th {
            background-color: #4CAF50;
            color: white;
        }
        tr:hover {
            background-color: #f1f1f1;
        }
        .btn {
            padding: 6px 12px;
            margin: 2px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            color: white;
        }
        .btn-edit { background-color: #2196F3; }
        .btn-delete { background-color: #f44336; }
        .btn-info { background-color: #31CC45; }
        .btn-add { background-color: #4CAF50; margin: 10px; }
        .btn:hover { opacity: 0.9; }
        .actions {
            display: flex;
            justify-content: center;
        }
    </style>
</head>
<body>
    <div>
        <h2>My ToDo List</h2>

        <div style="text-align:center;" >
            <a href="views/new.jsp">
                <button class="btn btn-add">➕ Add Task</button>
            </a>
        </div>

        <table>
            <thead>
                <tr>
                    <th>Title</th>
                    <th>Description</th>
                    <th>Status</th>
                    <th>Creation Date</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
            <%
                for(Task t : taskList){
            %>
                <tr>
                    <td><%= t.getTitle() %></td>
                    <td><%= t.getDescription() %></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/tasks?action=changeStatus&id=<%= t.getId() %>">
                        <%= t.getStatus().getCurrentStatus().getStatus() %>
                        </a>
                    </td>
                    <%
                        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd");
                    %>
                    <td><%= sdf.format(t.getDate()) %></td>
                    <td class="actions">
                        <a href="${pageContext.request.contextPath}/tasks?action=edit&id=<%= t.getId() %>">
                            <button class="btn btn-edit">Edit</button>
                        </a>
                        <a href="${pageContext.request.contextPath}/tasks?action=delete&id=<%= t.getId() %>">
                            <button class="btn btn-delete"> Delete</button>
                        </a>

                        <a href="${pageContext.request.contextPath}/tasks?action=info&id=<%= t.getId() %>">
                            <button class="btn btn-info"> Information </button>
                        </a>
                    </td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>

        <%
           String message = (String) session.getAttribute("alertMsg");
           if (message != null){
               session.removeAttribute("alertMsg");
        %>
            <div id="notification"
                 style="background: #4CAF50; color: white; padding: 10px;
                        margin: 10px auto; width: 50%; text-align: center;
                        border-radius: 5px;">
                <%= message %>
            </div>

            <script>
               setTimeout(() => {
                  document.getElementById("notification").style.display = "none";
               }, 3000);
            </script>
        <%
           }
        %>

    </div>
</body>
</html>
