<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.todoList.Model.Task" %>

<%
    Task task = (Task) request.getAttribute("task");
%>

<html>
<head>
    <title>Edit Task</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f9;
            margin: 0;
            padding: 0;
        }

        .container {
            max-width: 500px;
            margin: 50px auto;
            background-color: #fff;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0px 4px 10px rgba(0,0,0,0.1);
        }

        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 20px;
        }

        label {
            font-weight: bold;
            display: block;
            margin-top: 15px;
        }

        input[type="text"],
        input[type="date"],
        select {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            border-radius: 5px;
            border: 1px solid #ccc;
            box-sizing: border-box;
        }

        input[type="submit"] {
            width: 100%;
            background-color: #4CAF50;
            color: white;
            padding: 12px;
            margin-top: 20px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 16px;
        }

        input[type="submit"]:hover {
            background-color: #45a049;
        }

        .back-link {
            display: block;
            text-align: center;
            margin-top: 20px;
            color: #2196F3;
            text-decoration: none;
            font-weight: bold;
        }

        .back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Edit Task</h2>

        <form method="post" action="${pageContext.request.contextPath}/tasks">
            <input type="hidden" name="action" value="update"/>
            <input type="hidden" name="id" value="<%= task.getId() %>"/>

            <label>Title:</label>
            <input type="text" name="title" value="<%= task.getTitle() %>" />

            <label>Description:</label>
            <input type="text" name="description" value="<%= task.getDescription() %>" />

            <label>Actual Status: <%= task.getStatus().getCurrentStatus().getStatus() %></label>
            <select name="status">
                <option value="pending" <%= "pending".equals(task.getStatus().getCurrentStatus().getStatus()) ? "selected" : "" %>>Pending</option>
                <option value="done" <%= "done".equals(task.getStatus().getCurrentStatus().getStatus()) ? "selected" : "" %>>Done</option>
            </select>

            <label>Actual Target Date: <%= task.getDate() %></label>
            <input type="date" name="date" value="<%= task.getDate() %>"/>

            <input type="submit" value="Update Task"/>
        </form>

        <a class="back-link" href="${pageContext.request.contextPath}/tasks?action=list">Back to list</a>
    </div>
</body>
</html>
