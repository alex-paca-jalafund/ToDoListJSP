<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.todoList.Model.Task" %>

<%
    Task task = (Task) request.getAttribute("task");
%>

<html>
<head>
    <title><%= task.getTitle() %></title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f9fafc;
            margin: 0;
            padding: 0;
        }

        .container {
            max-width: 600px;
            margin: 50px auto;
            background-color: #fff;
            padding: 25px;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }

        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 25px;
        }

        .field {
            margin-bottom: 15px;
        }

        .field h4 {
            margin: 0 0 5px;
            color: #555;
        }

        .field p {
            margin: 0;
            padding: 8px 12px;
            background: #f4f6f8;
            border-radius: 5px;
            color: #222;
        }

        a.back-link {
            display: inline-block;
            margin-top: 20px;
            text-decoration: none;
            color: #2196F3;
            font-weight: bold;
        }

        a.back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2><%= task.getTitle() %></h2>

        <div class="field">
            <h4>Description</h4>
            <p><%= task.getDescription() %></p>
        </div>

        <div class="field">
            <h4>Due Date</h4>
            <p><%= task.getDate() %></p>
        </div>

        <div class="field">
            <h4>Status</h4>
            <p><%= task.getStatus().getCurrentStatus().getStatus() %></p>
        </div>

        <div class="field">
            <h4>Status Date</h4>
            <p><%= task.getStatus().getCurrentStatus().getDate() %></p>
        </div>

        <a href="${pageContext.request.contextPath}/tasks?action=list" class="back-link">← Back to list</a>
    </div>
</body>
</html>
