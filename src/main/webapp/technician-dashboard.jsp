
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.mvc.model.Technician"%>
<%@ page import="com.mvc.model.SupportTicket"%>

<%
Technician technician = (Technician) session.getAttribute("loggedInTechnician");

if (technician == null) {
	response.sendRedirect("login.jsp");
	return;
}

List<SupportTicket> tickets = (List<SupportTicket>) request.getAttribute("tickets");

if (tickets == null) {
	response.sendRedirect("TechnicianDashboardServlet");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>Technician Dashboard</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: Arial, sans-serif;
}

body {
	background-color: #f4f6f9;
	color: #333;
}

.dashboard-container {
	width: 95%;
	max-width: 1250px;
	margin: 35px auto;
}

/* Header */
.header {
	background-color: #1e293b;
	color: white;
	padding: 25px 30px;
	border-radius: 10px;
	margin-bottom: 25px;
}

.header h1 {
	margin-bottom: 10px;
	font-size: 26px;
}

.header p {
	color: #cbd5e1;
	font-size: 16px;
}

/* Sections */
.section {
	background-color: white;
	padding: 25px;
	border-radius: 10px;
	margin-bottom: 25px;
	box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.section h3 {
	margin-bottom: 20px;
	color: #1e293b;
	font-size: 20px;
}

/* Filter Form */
.filter-form {
	display: flex;
	align-items: end;
	gap: 15px;
	flex-wrap: wrap;
}

.filter-group {
	display: flex;
	flex-direction: column;
	gap: 8px;
}

label {
	font-weight: bold;
	font-size: 14px;
}

select {
	padding: 10px 12px;
	border: 1px solid #cbd5e1;
	border-radius: 6px;
	min-width: 180px;
	background-color: white;
	font-size: 14px;
}

button {
	padding: 11px 20px;
	background-color: #2563eb;
	color: white;
	border: none;
	border-radius: 6px;
	cursor: pointer;
	font-weight: bold;
}

button:hover {
	background-color: #1d4ed8;
}

.clear-btn {
	display: inline-block;
	padding: 11px 18px;
	background-color: #64748b;
	color: white;
	text-decoration: none;
	border-radius: 6px;
	font-size: 14px;
}

.clear-btn:hover {
	background-color: #475569;
}

/* Ticket Table */
.table-wrapper {
	width: 100%;
	overflow-x: auto;
}

table {
	width: 100%;
	border-collapse: collapse;
	min-width: 750px;
}

th {
	background-color: #1e293b;
	color: white;
	text-align: left;
	padding: 14px;
	font-size: 14px;
}

td {
	padding: 14px;
	border-bottom: 1px solid #e2e8f0;
	font-size: 14px;
}

tr:hover {
	background-color: #f8fafc;
}

/* Empty Message */
.empty-message {
	text-align: center;
	padding: 30px;
	color: #64748b;
}

/* Responsive Design */
@media ( max-width : 600px) {
	.dashboard-container {
		width: 95%;
		margin: 15px auto;
	}
	.header, .section {
		padding: 18px;
	}
	.filter-form {
		align-items: stretch;
		flex-direction: column;
	}
	.filter-group {
		width: 100%;
	}
	select, button, .clear-btn {
		width: 100%;
	}
}
.view-btn {
    display: inline-block;
    padding: 9px 15px;
    background-color: #2563eb;
    color: white;
    text-decoration: none;
    border-radius: 5px;
    font-size: 13px;
    font-weight: bold;
    white-space: nowrap;
}

.view-btn:hover {
    background-color: #1d4ed8;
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

		<!-- Dashboard Header -->

		<div class="header">

			<h1>
				Welcome,
				<%=technician.getTechnicianName()%>!
			</h1>
			<p>Technician Dashboard</p>



		</div>


		<!-- Filter Section -->

		<div class="section">

			<h3>Filter Tickets</h3>

			<form action="TechnicianDashboardServlet" method="get"
				class="filter-form">

				<div class="filter-group">

					<label>Filter By:</label> <select name="filterType" required>

						<option value="category">Category</option>
						<option value="urgency">Urgency</option>
						<option value="status">Status</option>

					</select>

				</div>


				<div class="filter-group">

					<label>Select Value:</label> <select name="filterValue" required>

						<option value="">-- Select Value --</option>

						<option value="Hardware">Hardware</option>
						<option value="Software">Software</option>
						<option value="Network">Network</option>

						<option value="Low">Low</option>
						<option value="Medium">Medium</option>
						<option value="High">High</option>
						<option value="Critical">Critical</option>

						<option value="Open">Open</option>
						<option value="In Progress">In Progress</option>
						<option value="Waiting for User">Waiting for User</option>
						<option value="Resolved">Resolved</option>

					</select>

				</div>


				<button type="submit">Apply Filter</button>

				<a href="TechnicianDashboardServlet" class="clear-btn">Clear
					Filter</a>

			</form>

		</div>


		<!-- Assigned Tickets Section -->

		<div class="section">

			<h3>Tickets Assigned to You</h3>

			<%
			if (tickets.isEmpty()) {
			%>

			<p class="empty-message">No tickets have been assigned to you
				yet.</p>

			<%
			} else {
			%>

			<div class="table-wrapper">

				<table>

					<tr>
						<th>Ticket Number</th>
						<th>Subject</th>
						<th>Category</th>
						<th>Urgency</th>
						<th>Status</th>
						<th>Created At</th>
						<th>Action</th>
					</tr>

					<%
					for (SupportTicket ticket : tickets) {
					%>

					<tr>

						<td><%=ticket.getTicketNumber()%></td>

						<td><%=ticket.getSubject()%></td>

						<td><%=ticket.getCategory()%></td>

						<td><%=ticket.getUrgency()%></td>

						<td><%=ticket.getStatus()%></td>

						<td><%=ticket.getCreatedAt()%></td>
						
						<td>
							<a href="TicketDetailsServlet?ticketId=<%=ticket.getTicketId()%>"
							class="view-btn">View Details
							</a>

					</tr>

					<%
					}
					%>

				</table>

			</div>

			<%
			}
			%>

		</div>

	</div>

</body>
</html>
