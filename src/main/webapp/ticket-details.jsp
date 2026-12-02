
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.mvc.model.SupportTicket" %>
<%@ page import="com.mvc.model.Technician" %>

<%
    Technician technician =
        (Technician) session.getAttribute("loggedInTechnician");

    if (technician == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    SupportTicket ticket =
        (SupportTicket) request.getAttribute("ticket");

    if (ticket == null) {
        response.sendRedirect("TechnicianDashboardServlet");
        return;
    }

    String success = request.getParameter("success");
    String error = request.getParameter("error");
%>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">
    <title>Ticket Details</title>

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

        .container {
            width: 90%;
            max-width: 900px;
            margin: 40px auto;
        }

        .header {
            background-color: #1e293b;
            color: white;
            padding: 25px;
            border-radius: 10px;
            margin-bottom: 25px;
        }

        .header h2 {
            margin-bottom: 8px;
        }

        .header p {
            color: #cbd5e1;
        }

        .details-card,
        .update-card {
            background-color: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.06);
            margin-bottom: 25px;
        }

        .detail-row {
            display: grid;
            grid-template-columns: 180px 1fr;
            gap: 15px;
            padding: 15px 0;
            border-bottom: 1px solid #e2e8f0;
        }

        .detail-label {
            font-weight: bold;
            color: #475569;
        }

        .detail-value {
            color: #1e293b;
            overflow-wrap: anywhere;
        }

        .description {
            white-space: pre-wrap;
            line-height: 1.6;
        }

        .back-btn {
            display: inline-block;
            margin-top: 25px;
            padding: 11px 20px;
            background-color: #64748b;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }

        .back-btn:hover {
            background-color: #475569;
        }

        /* Update form styling */

        .update-card h3 {
            margin-bottom: 20px;
            color: #1e293b;
        }

        .form-group {
            margin-bottom: 20px;
        }

        .form-group label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
            color: #475569;
        }

        .form-group select,
        .form-group textarea {
            width: 100%;
            padding: 12px;
            border: 1px solid #cbd5e1;
            border-radius: 6px;
            font-size: 15px;
        }

        .form-group textarea {
            min-height: 100px;
            resize: vertical;
        }

        .update-btn {
            padding: 12px 22px;
            background-color: #2563eb;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 15px;
        }

        .update-btn:hover {
            background-color: #1d4ed8;
        }

        .success-message {
            background-color: #dcfce7;
            color: #166534;
            padding: 12px;
            border-radius: 6px;
            margin-bottom: 20px;
        }

        .error-message {
            background-color: #fee2e2;
            color: #991b1b;
            padding: 12px;
            border-radius: 6px;
            margin-bottom: 20px;
        }

        @media (max-width: 600px) {

            .container {
                width: 95%;
                margin: 20px auto;
            }

            .details-card,
            .update-card {
                padding: 20px;
            }

            .detail-row {
                grid-template-columns: 1fr;
                gap: 8px;
            }
        }

    </style>

</head>

<body>

    <div class="container">

        <div class="header">

            <h2>Ticket Details</h2>

            <p>
                Ticket Number: <%= ticket.getTicketNumber() %>
            </p>

        </div>


        <!-- Ticket Information -->

        <div class="details-card">

            <div class="detail-row">
                <div class="detail-label">Ticket ID</div>
                <div class="detail-value">
                    <%= ticket.getTicketId() %>
                </div>
            </div>

            <div class="detail-row">
                <div class="detail-label">Ticket Number</div>
                <div class="detail-value">
                    <%= ticket.getTicketNumber() %>
                </div>
            </div>

            <div class="detail-row">
                <div class="detail-label">Employee ID</div>
                <div class="detail-value">
                    <%= ticket.getEmployeeId() %>
                </div>
            </div>

            <div class="detail-row">
                <div class="detail-label">Subject</div>
                <div class="detail-value">
                    <%= ticket.getSubject() %>
                </div>
            </div>

            <div class="detail-row">
                <div class="detail-label">Category</div>
                <div class="detail-value">
                    <%= ticket.getCategory() %>
                </div>
            </div>

            <div class="detail-row">
                <div class="detail-label">Description</div>
                <div class="detail-value description">
                    <%= ticket.getDescription() %>
                </div>
            </div>

            <div class="detail-row">
                <div class="detail-label">Urgency</div>
                <div class="detail-value">
                    <%= ticket.getUrgency() %>
                </div>
            </div>

            <div class="detail-row">
                <div class="detail-label">Status</div>
                <div class="detail-value">
                    <%= ticket.getStatus() %>
                </div>
            </div>

            <div class="detail-row">
                <div class="detail-label">Created At</div>
                <div class="detail-value">
                    <%= ticket.getCreatedAt() %>
                </div>
            </div>

            <div class="detail-row">
                <div class="detail-label">Resolved At</div>
                <div class="detail-value">
                    <%= ticket.getResolvedAt() != null
                        ? ticket.getResolvedAt()
                        : "Not Resolved Yet" %>
                </div>
            </div>

            <a href="TechnicianDashboardServlet" class="back-btn">
                Back to Dashboard
            </a>

        </div>


        <!-- Update Ticket Progress -->

        <div class="update-card">

            <h3>Update Ticket Progress</h3>

            <% if ("updated".equals(success)) { %>

                <div class="success-message">
                    Ticket updated successfully!
                </div>

            <% } %>

            <% if ("emptyNote".equals(error)) { %>

                <div class="error-message">
                    Please enter a progress note.
                </div>

            <% } else if ("failed".equals(error)) { %>

                <div class="error-message">
                    Failed to update the ticket. Please try again.
                </div>

            <% } %>


            <form action="UpdateTicketServlet" method="post">

                <!-- Hidden ticket ID -->

                <input type="hidden"
                       name="ticketId"
                       value="<%= ticket.getTicketId() %>">


                <!-- Select Status -->

                <div class="form-group">

                    <label for="status">Select New Status</label>

                    <select name="status" id="status" required>

                        <option value="Open"
                            <%= "Open".equals(ticket.getStatus()) ? "selected" : "" %>>
                            Open
                        </option>

                        <option value="In Progress"
                            <%= "In Progress".equals(ticket.getStatus()) ? "selected" : "" %>>
                            In Progress
                        </option>

                        <option value="Waiting for User"
                            <%= "Waiting for User".equals(ticket.getStatus()) ? "selected" : "" %>>
                            Waiting for User
                        </option>

                        <option value="Resolved"
                            <%= "Resolved".equals(ticket.getStatus()) ? "selected" : "" %>>
                            Resolved
                        </option>

                    </select>

                </div>


                <!-- Progress Note -->

                <div class="form-group">

                    <label for="updateNote">Progress Note</label>

                    <textarea
                        name="updateNote"
                        id="updateNote"
                        placeholder="Enter your progress update..."
                        maxlength="45"
                        required></textarea>

                </div>


                <button type="submit" class="update-btn">
                    Update Ticket
                </button>

            </form>

        </div>

    </div>

</body>
</html>
