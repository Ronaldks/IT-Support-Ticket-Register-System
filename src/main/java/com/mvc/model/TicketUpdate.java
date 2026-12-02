package com.mvc.model;
import java.time.LocalDateTime;

public class TicketUpdate {
	private int updateId;
	private int ticketId;
	private String updateNote;
	private Integer updatedBy;
	private LocalDateTime updatedAt;
	
	public TicketUpdate() {
		
	}
	
	public TicketUpdate(int updateId, int ticketId, String updateNote, Integer updatedBy, LocalDateTime updatedAt) {
		this.updateId = updateId;
		this.ticketId = ticketId;
		this.updateNote = updateNote;
		this.updatedBy = updatedBy;
		this.updatedAt = updatedAt;
	}
	
	public int getUpdateId() {
		return updateId;
	}

	public void setUpdateId(int updateId) {
		this.updateId = updateId;
	}

	public int getTicketId() {
		return ticketId;
	}

	public void setTicketId(int ticketId) {
		this.ticketId = ticketId;
	}

	public String getUpdateNote() {
		return updateNote;
	}

	public void setUpdateNote(String updateNote) {
		this.updateNote = updateNote;
	}

	public Integer getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(Integer updatedBy) {
		this.updatedBy = updatedBy;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	

}
