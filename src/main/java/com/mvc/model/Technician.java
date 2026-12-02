package com.mvc.model;

public class Technician {
	private int technicianId;
	private String technicianName;
	private String email;
	private String password;
	
	public Technician() {
		
	}
	
	public Technician(int technicianId, String technicianName, String email,String password) {
		this.technicianId = technicianId;
		this.technicianName = technicianName;
		this.email = email;
		this.password=password;
		
	}
	
	public int getTechnicianId() {
		return technicianId;
	}

	public void setTechnicianId(int technicianId) {
		this.technicianId = technicianId;
	}

	public String getTechnicianName() {
		return technicianName;
	}

	public void setTechnicianName(String technicianName) {
		this.technicianName = technicianName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) {
		this.password=password;
	}

}
