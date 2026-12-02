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
import com.mvc.model.Employee;
import com.mvc.model.SupportTicket;

@WebServlet("/MyTicketServlet")
public class MyTicketServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//get the existing employee session
		HttpSession session=request.getSession(false);
		
		//check whether employee is logged in
		if(session==null||session.getAttribute("loggedInEmployee")==null) {
			response.sendRedirect("login.jsp");
			return;
		}
		//retrieve logged-in employee
		Employee employee=(Employee) session.getAttribute("loggedInEmployee");
		
		int employeeId=employee.getEmpID();
		
		SupportTicketDAO ticketDAO=new SupportTicketDAO();
		
		List<SupportTicket>tickets=ticketDAO.getTicketsByEmployee(employeeId);
		
		request.setAttribute("tickets", tickets);
		
		request.getRequestDispatcher("my-tickets.jsp").forward(request, response);
		
		
				
		
	}

}
