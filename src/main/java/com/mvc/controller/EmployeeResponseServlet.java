package com.mvc.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mvc.dao.SupportTicketDAO;
import com.mvc.model.Employee;

@WebServlet("/EmployeeResponseServlet")
public class EmployeeResponseServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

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

		String ticketIdParam = request.getParameter("ticketId");
		String employeeResponse = request.getParameter("employeeResponse");

		int ticketId;

		try {
			ticketId = Integer.parseInt(ticketIdParam);
		} catch (Exception e) {
			response.sendRedirect("MyTicketServlet");
			return;
		}

		SupportTicketDAO ticketDAO = new SupportTicketDAO();

		boolean updated = ticketDAO.updateEmployeeResponse(ticketId, employeeId, employeeResponse);

		if (updated) {
			response.sendRedirect("MyTicketServlet?Success=reponseUpdated");
		} else {
			response.sendRedirect("MyTicketServlet?error=responseFailed");
		}
	}

}
