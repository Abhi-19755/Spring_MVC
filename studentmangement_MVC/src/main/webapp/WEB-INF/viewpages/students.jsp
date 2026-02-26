<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.util.List, com.demo.model.Student" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Students</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f4f6f8;
        padding: 20px;
    }

    .container {
        display: flex;
        flex-wrap: wrap;
        gap: 20px;
    }

    .card {
        background-color: #ffffff;
        width: 260px;
        padding: 15px;
        border-radius: 10px;
        box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        transition: transform 0.3s, box-shadow 0.3s;
    }

    .card:hover {
        transform: translateY(-5px);
        box-shadow: 0 8px 18px rgba(0,0,0,0.15);
    }

    .card h3 {
        margin: 0 0 10px;
        color: #333;
    }

    .card p {
        margin: 4px 0;
        color: #555;
        font-size: 14px;
    }

    .card .label {
        font-weight: bold;
        color: #000;
    }

    .actions {
        margin-top: 10px;
    }

    .actions a {
        text-decoration: none;
        padding: 6px 10px;
        margin-right: 5px;
        border-radius: 5px;
        font-size: 13px;
        color: white;
    }

    .edit {
        background-color: #007bff;
    }

    .delete {
        background-color: #dc3545;
    }
</style>

</head>
<body>

<h2>Students List</h2>

<%
    List<Student> students = (List<Student>) request.getAttribute("students");
%>

<div class="container">

<%
    for(Student s : students) {
%>
    <div class="card">
        <h3><%= s.getName() %></h3>

        <p><span class="label">ID:</span> <%= s.getId() %></p>
        <p><span class="label">Email:</span> <%= s.getEmail() %></p>
        <p><span class="label">Course:</span> <%= s.getCourse() %></p>
        <p><span class="label">Mobile:</span> <%= s.getMobile_no() %></p>

        <div class="actions">
            <a class="edit" href="edit/<%= s.getId()  %>">Edit</a>
            <a class="delete" href="delete/<%= s.getId() %>">Delete</a>
        </div>
    </div>
<%
    }
%>

</div>

</body>
</html>
