
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.mvc.model.Employee" %>
<%@ page import="com.mvc.model.SupportTicket" %>

<%
    Employee employee =
        (Employee) session.getAttribute("loggedInEmployee");

    if (employee == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<SupportTicket> tickets =
        (List<SupportTicket>) request.getAttribute("tickets");

    if (tickets == null) {
        response.sendRedirect("MyTicketServlet");
        return;
    }

    String success = request.getParameter("success");
    String error = request.getParameter("error");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Tickets</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #F4F1FA;
        margin: 0;
        padding: 0;
    }

    .container {
        width: 90%;
        margin: 40px auto;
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
        margin-bottom: 25px;
    }

    .table-container {
        overflow-x: auto;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 20px;
    }

    th {
        background-color: #7770B5;
        color: white;
        padding: 14px;
        text-align: left;
    }

    td {
        padding: 13px;
        border-bottom: 1px solid #E5E1EF;
        color: #514A78;
    }

    tr:hover {
        background-color: #F9F8FC;
    }

    .status {
        padding: 6px 12px;
        border-radius: 15px;
        font-size: 12px;
        font-weight: bold;
        display: inline-block;
    }

    .open {
        background-color: #FFF0D5;
        color: #A87519;
    }

    .resolved {
        background-color: #DDF3E8;
        color: #32805D;
    }

    .in-progress {
        background-color: #E6E3FA;
        color: #655DA5;
    }

    .waiting-for-user {
        background-color: #FFF0D5;
        color: #A87519;
    }

    .response-form {
        display: flex;
        gap: 6px;
        flex-wrap: wrap;
    }

    .response-btn {
        padding: 8px 12px;
        border: none;
        border-radius: 5px;
        cursor: pointer;
        color: white;
        font-size: 12px;
    }

    .resolved-btn {
        background-color: #32805D;
    }

    .open-btn {
        background-color: #7770B5;
    }

    .response-btn:hover {
        opacity: 0.85;
    }

    .back-btn {
        display: inline-block;
        margin-top: 25px;
        padding: 11px 20px;
        background-color: #7770B5;
        color: white;
        text-decoration: none;
        border-radius: 7px;
    }

    .back-btn:hover {
        background-color: #514A78;
    }

    .no-tickets {
        text-align: center;
        padding: 30px;
        color: #858096;
    }

    .success-message {
        background-color: #DDF3E8;
        color: #32805D;
        padding: 12px;
        border-radius: 6px;
        margin: 15px 0;
    }

    .error-message {
        background-color: #FCE4E4;
        color: #A33A3A;
        padding: 12px;
        border-radius: 6px;
        margin: 15px 0;
    }
</style>

</head>

<body>

<div class="container">

    <h2>My Tickets</h2>

    <p class="welcome-message">
        Hello <%= employee.getName() %>!
        Here are the support tickets you have submitted.
    </p>

    <% if ("responseUpdated".equals(success)) { %>

        <div class="success-message">
            Your response has been submitted successfully!
        </div>

    <% } %>

    <% if ("responseFailed".equals(error)) { %>

        <div class="error-message">
            Unable to submit your response. Please try again.
        </div>

    <% } %>

    <div class="table-container">

        <table>

            <tr>
                <th>Ticket ID</th>
                <th>Subject</th>
                <th>Category</th>
                <th>Urgency</th>
                <th>Technician Name</th>
                <th>Status</th>
                <th>Created Date</th>
            </tr>

            <%
                if (tickets.isEmpty()) {
            %>

                <tr>
                    <td colspan="7" class="no-tickets">
                        You haven't submitted any tickets yet.
                    </td>
                </tr>

            <%
                } else {
                    for (SupportTicket ticket : tickets) {

                        String status = ticket.getStatus() == null
                            ? "" : ticket.getStatus();

                        String statusClass =
                            status.toLowerCase().replace(" ", "-");
            %>

                <tr>

                    <td>
                        <%= ticket.getTicketId() %>
                    </td>

                    <td>
                        <%= ticket.getSubject() %>
                    </td>

                    <td>
                        <%= ticket.getCategory() %>
                    </td>

                    <td>
                        <%= ticket.getUrgency() %>
                    </td>

                    <td>
                        <%= ticket.getTechnicianName() != null
                            ? ticket.getTechnicianName()
                            : "Not Assigned" %>
                    </td>

                    <td>

                        <span class="status <%= statusClass %>">
                            <%= status.isEmpty()
                                ? "Not Available" : status %>
                        </span>

                        <% if ("Waiting for User".equals(status)) { %>

                            <form action="<%= request.getContextPath() %>/EmployeeResponseServlet"
                                  method="post"
                                  class="response-form">

                                <input type="hidden"
                                       name="ticketId"
                                       value="<%= ticket.getTicketId() %>">

                                <button type="submit"
                                        name="employeeResponse"
                                        value="Resolved"
                                        class="response-btn resolved-btn">
                                    Resolved
                                </button>

                                <button type="submit"
                                        name="employeeResponse"
                                        value="Still Open"
                                        class="response-btn open-btn">
                                    Still Open
                                </button>

                            </form>

                        <% } %>

                    </td>

                    <td>
                        <%= ticket.getCreatedAt() == null
                            ? "Not Available"
                            : ticket.getCreatedAt().toString().replace("T", " ") %>
                    </td>

                </tr>

            <%
                    }
                }
            %>

        </table>

    </div>

    <a href="EmployeeDashboardServlet" class="back-btn">
        Back to Dashboard
    </a>

</div>

</body>
</html>
