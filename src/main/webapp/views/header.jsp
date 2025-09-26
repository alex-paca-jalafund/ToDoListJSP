<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<style>
    .header {
        background-color: green;
        padding: 15px;
    }
    .header a {
        color: black;
        text-decoration: none;
        font-size: 20px;
        font-weight: bold;
    }
</style>

<div class="header">
    <a href="${pageContext.request.contextPath}/tasks?action=list">Simple To Do</a>
</div>