<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login</title>
    <link rel="stylesheet" href="style.css">
</head>

<style>

* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: Arial, sans-serif;
}

body {
    height: 100vh;
    background: linear-gradient(135deg, #667eea, #764ba2);
    display: flex;
    justify-content: center;
    align-items: center;
}

.login-container {
    background: white;
    width: 350px;
    padding: 30px;
    border-radius: 10px;
    box-shadow: 0 15px 25px rgba(0,0,0,0.2);
}

.login-container h2 {
    text-align: center;
    margin-bottom: 20px;
}

.input-group {
    margin-bottom: 15px;
}

.input-group label {
    display: block;
    margin-bottom: 5px;
    font-weight: bold;
}

.input-group input {
    width: 100%;
    padding: 10px;
    border: 1px solid #ccc;
    border-radius: 5px;
}

button {
    width: 100%;
    padding: 12px;
    background: #667eea;
    color: white;
    border: none;
    border-radius: 5px;
    font-size: 16px;
    cursor: pointer;
}

button:hover {
    background: #5a67d8;
}

.register-text {
    text-align: center;
    margin-top: 15px;
}

.register-text a {
    color: #667eea;
    text-decoration: none;
    font-weight: bold;
}



</style>
<body>

<div class="login-container">
    <h2>Login</h2> 

    <form id="loginForm" action="validate">
        <div class="input-group">
            <label>Email</label>
            <input type="email" name="email" id="email" placeholder="Enter email" required />
        </div>

        <div class="input-group">
            <label>Password</label>
            <input type="password" name="password" id="password" placeholder="Enter password" required />
        </div>

        <button type="submit">Login</button>
    </form>


</div>

<script src="script.js"></script>
</body>
</html>
