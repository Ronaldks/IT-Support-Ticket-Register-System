package com.mvc.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mvc.dao.SupportTicketDAO;
import com.mvc.model.SupportTicket;
import com.mvc.model.Technician;

@WebServlet("/TechnicianDashboardServlet")
public class TechnicianDashboardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("loggedInTechnician") == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		Technician technician = (Technician) session.getAttribute("loggedInTechnician");

		int technicianId = technician.getTechnicianId();

		SupportTicketDAO ticketDAO = new SupportTicketDAO();

		String filterType = request.getParameter("filterType");
		String filterValue = request.getParameter("filterValue");
		
		System.out.println("Filter Type: "+filterType);
		System.out.println("Filter Value: "+filterValue);

		List<SupportTicket> tickets;

		if (filterType == null || filterValue == null || filterValue.isEmpty()) {
			tickets = ticketDAO.getTicketsByTechnician(technicianId);
		} else if (filterType.equals("category")) {
			tickets = ticketDAO.getTicketByCategory(technicianId, filterValue);

		} else if (filterType.equals("urgency")) {
			tickets = ticketDAO.getTicketsByUrgency(technicianId, filterValue);
		} else if (filterType.equals("status")) {
			tickets = ticketDAO.getTicketsByStatus(technicianId, filterValue);
		} else {
			tickets = ticketDAO.getTicketsByTechnician(technicianId);
		}

		request.setAttribute("tickets", tickets);
		request.setAttribute("filterType", filterType);
		request.setAttribute("filterValue", filterValue);

		request.getRequestDispatcher("technician-dashboard.jsp").forward(request, response);

	}

}
