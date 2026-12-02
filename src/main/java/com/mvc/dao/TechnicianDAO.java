package com.mvc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mvc.model.Technician;
import com.mvc.util.DBConnection;

public class TechnicianDAO {
	
	public Technician login(String email,String password) {
		Technician technician=null;
		String sql="SELECT * FROM technicians WHERE email=? AND password=?";
		
		try(Connection conn=DBConnection.getConnection();
				PreparedStatement ps=conn.prepareStatement(sql)){
			ps.setString(1, email);
			ps.setString(2, password);
			
			ResultSet rs=ps.executeQuery();
			
			if(rs.next()) {
				technician=new Technician();
				
				technician.setTechnicianId(rs.getInt("technician_id"));
				technician.setTechnicianName(rs.getString("technician_name"));
				technician.setEmail(rs.getString("email"));
				technician.setPassword(rs.getString("password"));
				
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return technician;
	}
	
	public List<Technician> getAllTechnicians(){
	
		List<Technician>technicians=new ArrayList<Technician>();
		String sql="SELECT * FROM technicians";
		
		try(Connection conn=DBConnection.getConnection();
				PreparedStatement ps=conn.prepareStatement(sql)){
			
			ResultSet rs=ps.executeQuery();
			
			while(rs.next()) {
				Technician technician=new Technician();
				technician.setTechnicianId(rs.getInt("technician_id"));
				technician.setTechnicianName(rs.getString("technician_name"));
				technician.setEmail(rs.getString("email"));
				
				technicians.add(technician);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return technicians;
	}

}
