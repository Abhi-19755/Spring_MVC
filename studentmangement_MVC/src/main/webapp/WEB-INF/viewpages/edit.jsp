<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.demo.model.Student" %>

<!DOCTYPE html>
<html>
<head>
    <title>Update Student</title>
    <style>
        body {
            font-family: Arial;
            background: #f4f6f8;
        }
        .form-container {
            width: 400px;
            margin: 60px auto;
            background: white;
            padding: 25px;
            border-radius: 8px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        label {
            display: block;
            margin-top: 12px;
            font-weight: bold;
        }
        input {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
        }
        button {
            margin-top: 20px;
            width: 100%;
            padding: 10px;
            background: #007bff;
            color: white;
            border: none;
        }
    </style>
</head>

<body>

<div class="form-container">
    <h2>Update Form</h2>

      <%
        Student stu = (Student) request.getAttribute("student");
    %>
    
    
    <form action="update" method="post">
    
  

        <input type="hidden" name="id" value="<%= stu.getId() %>">

        <label>Name</label>
        <input type="text" name="name" value="<%= stu.getName() %>" required>

        <label>Email</label>
        <input type="email" name="email" value="<%= stu.getEmail() %>" required>

        <label>Password</label>
        <input type="password" name="password" value="<%= stu.getPassword() %>" required>

        <label>Course</label>
        <input type="text" name="course" value="<%= stu.getCourse() %>" required>

        <label>Mobile Number</label>
        <input type="text" name="mobile_no"
               value="<%= stu.getMobile_no() %>" required>

        <button type="submit">Update</button>
    </form>
</div>

</body>
</html>
