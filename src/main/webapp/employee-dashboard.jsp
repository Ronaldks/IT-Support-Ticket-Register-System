
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="com.mvc.model.Employee"%>

<%
Employee employee = (Employee) session.getAttribute("loggedInEmployee");

if (employee == null) {
	response.sendRedirect("login.jsp");
	return;
}

Integer totalTickets = (Integer) request.getAttribute("totalTickets");
Integer openTickets = (Integer) request.getAttribute("openTickets");
Integer resolvedTickets = (Integer) request.getAttribute("resolvedTickets");

// Default values if statistics are not available
if (totalTickets == null)
	totalTickets = 0;
if (openTickets == null)
	openTickets = 0;
if (resolvedTickets == null)
	resolvedTickets = 0;
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Dashboard</title>

<style>
body {
	font-family: Arial, sans-serif;
	background-color: #F4F1FA;
	margin: 0;
	padding: 0;
}

.dashboard-container {
	width: 90%;
	margin: 80px auto 50px;
	padding: 30px;
	background-color: #FFFFFF;
	border-radius: 12px;
	box-shadow: 0 5px 20px rgba(81, 74, 120, 0.10);
}

h2 {
	color: #514A78;
	margin-bottom: 10px;
}

.welcome-message {
	color: #858096;
	font-size: 16px;
	margin-bottom: 35px;
}

.stats-container {
	display: flex;
	gap: 20px;
	margin-top: 25px;
}

.stat-card {
	flex: 1;
	background-color: #F9F8FC;
	padding: 25px;
	border-radius: 10px;
	text-align: center;
	border: 1px solid #E5E1EF;
}

.stat-card h3 {
	color: #858096;
	font-size: 15px;
	margin-bottom: 15px;
}

.stat-card h1 {
	color: #514A78;
	font-size: 32px;
	margin: 0;
}

.total {
	border-top: 4px solid #7770B5;
}

.open {
	border-top: 4px solid #D6A24A;
}

.resolved {
	border-top: 4px solid #55A582;
}

.dashboard-actions {
	display: flex;
	gap: 15px;
	margin-top: 35px;
}

.action-btn {
	display: inline-block;
	padding: 12px 22px;
	background-color: #7770B5;
	color: white;
	text-decoration: none;
	border-radius: 8px;
	font-size: 15px;
	font-weight: bold;
	transition: 0.3s;
}

.action-btn:hover {
	background-color: #514A78;
}

.my-tickets-btn {
	background-color: #FFFFFF;
	color: #514A78;
	border: 1px solid #7770B5;
}

.my-tickets-btn:hover {
	background-color: #F4F1FA;
}
.logout-btn {
    position: absolute;
    top: 20px;
    right: 30px;
    padding: 10px 20px;
    background-color: #D9534F;
    color: white;
    text-decoration: none;
    border-radius: 6px;
    font-weight: bold;
}

.logout-btn:hover {
    background-color: #C9302C;
}
</style>
</head>

<body>
	<a href="LogoutServlet" class="logout-btn">Logout</a>
	<div class="dashboard-container">

		<h2>
			Welcome,
			<%=employee.getName()%>!
		</h2>

		<p class="welcome-message">Welcome to your IT Support Dashboard!</p>

		<div class="stats-container">

			<div class="stat-card total">
				<h3>Total Tickets</h3>
				<h1><%=totalTickets%></h1>
			</div>

			<div class="stat-card open">
				<h3>Open Tickets</h3>
				<h1><%=openTickets%></h1>
			</div>

			<div class="stat-card resolved">
				<h3>Resolved Tickets</h3>
				<h1><%=resolvedTickets%></h1>
			</div>

		</div>

		<div class="dashboard-actions">

			<a href="create-ticket.jsp" class="action-btn">+ Create New
				Ticket</a> <a href="my-tickets.jsp" class="action-btn my-ticket-btn">My
				Tickets</a>
		</div>

	</div>

</body>
</html>
