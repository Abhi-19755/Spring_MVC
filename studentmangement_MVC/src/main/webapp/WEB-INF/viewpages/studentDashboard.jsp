<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.demo.model.Student"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>hi</h1>
<% Student s = (Student) request.getAttribute("students"); %>
<p> <%= s.getId() %> </p>
<p> <%= s.getName() %> </p>
<p> <%= s.getEmail() %> </p>
<p> <%= s.getCourse()%> </p>
<p> <%= s.getMobile_no() %> </p>

</body>
</html>