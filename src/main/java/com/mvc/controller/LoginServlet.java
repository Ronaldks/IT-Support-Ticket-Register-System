package com.mvc.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mvc.dao.EmployeeDAO;
import com.mvc.dao.TechnicianDAO;
import com.mvc.model.Employee;
import com.mvc.model.Technician;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		
		EmployeeDAO employeeDAO=new EmployeeDAO();
		TechnicianDAO technicianDAO=new TechnicianDAO();
		
		Employee employee=employeeDAO.login(email,password);
		
		if(employee!=null) {
			HttpSession session=request.getSession();
			
			session.setAttribute("loggedInEmployee", employee);
			response.sendRedirect("EmployeeDashboardServlet");
			
		}else {
			Technician technician=technicianDAO.login(email, password);
			
			if(technician!=null) {
				HttpSession session=request.getSession();
				session.setAttribute("loggedInTechnician", technician);
				response.sendRedirect("TechnicianDashboardServlet");
				
			}else {
				response.sendRedirect("login.jsp?error=invalid");
			}
			
		}
		
	}
}
