package com.mvc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.mvc.model.Employee;
import com.mvc.util.DBConnection;
public class EmployeeDAO {
	public Employee login(String email,String password) {
		Employee employee=null;
		String sql="SELECT * FROM employees WHERE email=? AND password=?";
		
		try(Connection conn=DBConnection.getConnection();
				PreparedStatement ps=conn.prepareStatement(sql)){
			ps.setString(1, email);
			ps.setString(2, password);
			
			ResultSet rs=ps.executeQuery();
			
			if(rs.next()) {
				employee=new Employee();
				
				employee.setEmpID(rs.getInt("employee_id"));
				employee.setName(rs.getString("name"));
				employee.setEmail(rs.getString("email"));
				employee.setPassword(rs.getString("password"));
				employee.setRole(rs.getString("role"));
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return employee;
	}
}
