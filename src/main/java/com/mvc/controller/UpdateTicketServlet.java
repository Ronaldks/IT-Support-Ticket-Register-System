
package com.mvc.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mvc.dao.SupportTicketDAO;
import com.mvc.model.Technician;

@WebServlet("/UpdateTicketServlet")
public class UpdateTicketServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {


        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("loggedInTechnician") == null) {

            response.sendRedirect("login.jsp");
            return;
        }

        Technician technician =
            (Technician) session.getAttribute("loggedInTechnician");

        int technicianId = technician.getTechnicianId();

        String ticketIdParam = request.getParameter("ticketId");
        String status = request.getParameter("status");
        String updateNote = request.getParameter("updateNote");

        int ticketId;

        try {
            ticketId = Integer.parseInt(ticketIdParam);
        } catch (Exception e) {
            response.sendRedirect("TechnicianDashboardServlet");
            return;
        }

        // Validate status
        if (status == null ||
            !(status.equals("Open") ||
              status.equals("In Progress") ||
              status.equals("Waiting for User") ||
              status.equals("Resolved"))) {

            response.sendRedirect(
                "TicketDetailsServlet?ticketId=" + ticketId);
            return;
        }

        // Validate progress note
        if (updateNote == null || updateNote.trim().isEmpty()) {

            response.sendRedirect(
                "TicketDetailsServlet?ticketId=" + ticketId +
                "&error=emptyNote");

            return;
        }

        // Update ticket
        SupportTicketDAO ticketDAO = new SupportTicketDAO();

        boolean updated = ticketDAO.updateTicketProgress(
            ticketId,
            technicianId,
            status,
            updateNote.trim()
        );

        if (updated) {

            response.sendRedirect(
                "TicketDetailsServlet?ticketId=" + ticketId +
                "&success=updated");

        } else {

            response.sendRedirect(
                "TicketDetailsServlet?ticketId=" + ticketId +
                "&error=failed");
        }
    }
}
