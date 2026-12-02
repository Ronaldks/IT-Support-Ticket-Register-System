package com.mvc.model;
import java.time.LocalDateTime;

public class SupportTicket {
	private int ticketId;
	private String ticketNumber;
	private int employeeId;
	private String subject;
	private String category;
	private String description;
	private String urgency;
	private Integer technicianId;
	private String status;
	private LocalDateTime createdAt;
	private LocalDateTime resolvedAt;
	private String technicianName;
	
	public SupportTicket() {
		
	}
	
	public SupportTicket(int ticketId, String ticketNumber, int employeeId, String subject, String category,
			String description, String urgency, Integer technicianId, String status, LocalDateTime createdAt,
			LocalDateTime resolvedAt) {
		this.ticketId = ticketId;
		this.ticketNumber = ticketNumber;
		this.employeeId = employeeId;
		this.subject = subject;
		this.category = category;
		this.description = description;
		this.urgency = urgency;
		this.technicianId = technicianId;
		this.status = status;
		this.createdAt = createdAt;
		this.resolvedAt = resolvedAt;
	}
	
	public int getTicketId() {
		return ticketId;
	}

	public void setTicketId(int ticketId) {
		this.ticketId = ticketId;
	}

	public String getTicketNumber() {
		return ticketNumber;
	}

	public void setTicketNumber(String ticketNumber) {
		this.ticketNumber = ticketNumber;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getUrgency() {
		return urgency;
	}

	public void setUrgency(String urgency) {
		this.urgency = urgency;
	}

	public Integer getTechnicianId() {
		return technicianId;
	}

	public void setTechnicianId(Integer technicianId) {
		this.technicianId = technicianId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getResolvedAt() {
		return resolvedAt;
	}

	public void setResolvedAt(LocalDateTime resolvedAt) {
		this.resolvedAt = resolvedAt;
	}
	public String getTechnicianName() {
		return technicianName;
	}

	public void setTechnicianName(String technicianName) {
		this.technicianName = technicianName;
	}


}
