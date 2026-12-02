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
import com.mvc.dao.TechnicianDAO;
import com.mvc.model.Employee;
import com.mvc.model.SupportTicket;
import com.mvc.model.Technician;

@WebServlet("/CreateTicketServlet")
public class CreateTicketServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session=request.getSession(false);
		
		if(session==null||session.getAttribute("loggedInEmployee")==null) {
			response.sendRedirect("login.jsp");
			return;
		}
		TechnicianDAO technicianDAO=new TechnicianDAO();
		List<Technician>technicians=technicianDAO.getAllTechnicians();
		
		request.setAttribute("technicians", technicians);
		
		request.getRequestDispatcher("create-ticket.jsp").forward(request, response);
		
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("loggedInEmployee") == null) {

			response.sendRedirect("login.jsp");
			return;
		}

		Employee employee = (Employee) session.getAttribute("loggedInEmployee");

		int employeeId = employee.getEmpID();

		String subject = request.getParameter("subject");
		String category = request.getParameter("category");
		String description = request.getParameter("description");
		String urgency = request.getParameter("urgency");

		SupportTicket ticket = new SupportTicket();
		ticket.setEmployeeId(employeeId);
		ticket.setSubject(subject);
		ticket.setCategory(category);
		ticket.setDescription(description);
		ticket.setUrgency(urgency);
		String technicianIdParam = request.getParameter("technicianId");

		if (technicianIdParam != null && !technicianIdParam.trim().isEmpty()) {
		    ticket.setTechnicianId(Integer.parseInt(technicianIdParam));
		} else {
		    ticket.setTechnicianId(null);
		}
		SupportTicketDAO ticketDAO = new SupportTicketDAO();

		boolean result = ticketDAO.createTicket(ticket);

		if (result) {
			response.sendRedirect("MyTicketServlet");
		} else {
			response.sendRedirect("create-ticket.jsp?error=failed");
		}

	}

}
