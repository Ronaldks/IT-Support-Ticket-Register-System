
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<%@ page import="com.mvc.model.Employee" %>
<%@ page import="java.util.List" %>
<%@ page import="com.mvc.model.Technician" %>

<%
Employee employee = (Employee) session.getAttribute("loggedInEmployee");

if (employee == null) {
    response.sendRedirect("login.jsp");
    return;
}

List<Technician> technicians =
    (List<Technician>) request.getAttribute("technicians");

if (technicians == null) {
    response.sendRedirect("CreateTicketServlet");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Create New Ticket</title>

<style>
body {
    font-family: Arial, sans-serif;
    background-color: #F4F1FA;
    margin: 0;
    padding: 0;
}

.container {
    width: 50%;
    margin: 40px auto;
    padding: 30px;
    background-color: white;
    border-radius: 12px;
    box-shadow: 0 5px 20px rgba(81, 74, 120, 0.10);
}

h2 {
    color: #514A78;
    margin-bottom: 10px;
}

.welcome-message {
    color: #858096;
    margin-bottom: 25px;
}

label {
    display: block;
    margin-top: 18px;
    margin-bottom: 8px;
    color: #514A78;
    font-weight: bold;
}

input, select, textarea {
    width: 100%;
    padding: 12px;
    border: 1px solid #D8D3E8;
    border-radius: 7px;
    box-sizing: border-box;
    font-size: 14px;
}

textarea {
    height: 120px;
    resize: vertical;
}

button {
    margin-top: 25px;
    padding: 12px 22px;
    background-color: #7770B5;
    color: white;
    border: none;
    border-radius: 7px;
    cursor: pointer;
    font-size: 15px;
}

button:hover {
    background-color: #514A78;
}

.back-btn {
    display: inline-block;
    margin-top: 20px;
    color: #7770B5;
    text-decoration: none;
}
</style>
</head>

<body>

<div class="container">

    <p class="welcome-message">
        Hello <%= employee.getName() %>! Submit your technical issues below.
    </p>

    <form action="CreateTicketServlet" method="post">

        <label>Subject</label>
        <input type="text" name="subject"
            placeholder="Enter ticket subject" required>

        <label>Category</label>
        <select name="category" required>
            <option value="">Select Category</option>
            <option value="Hardware">Hardware</option>
            <option value="Software">Software</option>
            <option value="Network">Network</option>
        </select>

        <label>Description</label>
        <textarea name="description"
            placeholder="Describe your issue..." required></textarea>

        <label>Assign Technician</label>
        <select name="technicianId">
            <option value="">-- No technician selected --</option>

            <%
            for (Technician technician : technicians) {
            %>

                <option value="<%= technician.getTechnicianId() %>">
                    <%= technician.getTechnicianName() %>
                </option>

            <%
            }
            %>
        </select>

        <label>Urgency</label>
        <select name="urgency" required>
            <option value="">Select Urgency</option>
            <option value="Low">Low</option>
            <option value="Medium">Medium</option>
            <option value="High">High</option>
        </select>

        <button type="submit">Submit Ticket</button>

    </form>

    <a href="EmployeeDashboardServlet" class="back-btn">
        Back to Dashboard
    </a>

</div>

</body>
</html>
