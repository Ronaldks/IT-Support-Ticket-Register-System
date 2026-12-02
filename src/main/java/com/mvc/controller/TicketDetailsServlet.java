package com.mvc.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mvc.dao.SupportTicketDAO;
import com.mvc.model.SupportTicket;
import com.mvc.model.Technician;

@WebServlet("/TicketDetailsServlet")
public class TicketDetailsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session=request.getSession(false);
		
		if(session==null || session.getAttribute("loggedInTechnician")==null) {
			
			response.sendRedirect("login.jsp");
			return;
		}
		Technician technician=(Technician) session.getAttribute("loggedInTechnician");
		
		int technicianId=technician.getTechnicianId();
		
		String ticketIdParam=request.getParameter("ticketId");
		
		if(ticketIdParam==null||ticketIdParam.trim().isEmpty()) {
			response.sendRedirect("TechnicianDashboardServlet");
			return;
		}
		int ticketId;
		
		try {
			ticketId=Integer.parseInt(ticketIdParam);
			
		}catch (Exception e) {
			e.printStackTrace();
			response.sendRedirect("TechnicianDashboardServlet");
			return;
		}
		SupportTicketDAO ticketDAO=new SupportTicketDAO();
		
		SupportTicket ticket=ticketDAO.getTicketbyId(ticketId, technicianId);
		
		if(ticket==null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND,"Ticket not found or not assigned to you");
			return;
		}
		
		request.setAttribute("ticket", ticket);
		request.getRequestDispatcher("ticket-details.jsp").forward(request, response);
		
	}

}
