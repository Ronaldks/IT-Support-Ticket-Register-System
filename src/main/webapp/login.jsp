<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>IT Support Ticket Register</title>

<style>
body {
	font-family: Arial, sans-serif;
	background-color: #F4F1FA;
	margin: 0;
	padding: 0;
}

.login-container {
	width: 350px;
	margin: 100px auto;
	padding: 30px;
	background-color: #FFFFFF;
	border-radius: 12px;
	box-shadow: 0 5px 20px rgba(81, 74, 120, 0.10);
}

.login-container h2 {
	text-align: center;
	color: #514A78;
}

.login-container p {
	text-align: center;
	color: #858096;
	margin-bottom: 25px;
}

label {
	display: block;
	margin-bottom: 8px;
	font-weight: bold;
	color: #514A78;
}

input {
	width: 100%;
	padding: 11px;
	margin-bottom: 20px;
	border: 1px solid #DDD8EA;
	border-radius: 6px;
	box-sizing: border-box;
}

input:focus {
	outline: none;
	border-color: #7770B5;
}

button {
	width: 100%;
	padding: 12px;
	background-color: #7770B5;
	color: white;
	border: none;
	border-radius: 6px;
	font-size: 16px;
	cursor: pointer;
}

button:hover {
	background-color: #665DA0;
}
</style>
</head>
<body>

	<div class="login-container">
		<h2>IT Support Ticket Register Portal</h2>
		<p>Login To Your Account</p>
		<%
		String error = request.getParameter("error");
		if ("invalid".equals(error)) {
		%>
		<p style="color: red;">Invalid Email or Password</p>
		<%
		}
		%>
		<form action="LoginServlet" method="post">
			<label>Email</label> <input type="email" name="email"
				placeholder="Enter you email" required> <label>Password</label>
			<input type="password" name="password"
				placeholder="Enter Your Password" required>

			<button type="submit">Login</button>
		</form>
	</div>


</body>
</html>