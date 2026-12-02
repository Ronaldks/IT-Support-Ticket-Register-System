
package com.mvc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.mvc.model.SupportTicket;
import com.mvc.util.DBConnection;

public class SupportTicketDAO {

	// Get total tickets submitted by an employee
	public int getTotalTickets(int employeeId) {

		int count = 0;

		String sql = "SELECT COUNT(*) FROM support_tickets WHERE employee_id=?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, employeeId);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				count = rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return count;
	}

	// Get open tickets submitted by an employee
	public int getOpenTickets(int employeeId) {

		int count = 0;

		String sql = "SELECT COUNT(*) FROM support_tickets WHERE employee_id=? AND status='Open'";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, employeeId);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				count = rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return count;
	}

	// Get resolved tickets submitted by an employee
	public int getResolvedTickets(int employeeId) {

		int count = 0;

		String sql = "SELECT COUNT(*) FROM support_tickets WHERE employee_id=? AND status='Resolved'";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, employeeId);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				count = rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return count;
	}

	// Get all tickets submitted by a particular employee
	public List<SupportTicket> getTicketsByEmployee(int employeeId) {

		List<SupportTicket> tickets = new ArrayList<>();

		String sql = "SELECT st.*, t.technician_name " + "FROM support_tickets st " + "LEFT JOIN technicians t "
				+ "ON st.technician_id = t.technician_id " + "WHERE st.employee_id = ?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, employeeId);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				SupportTicket ticket = new SupportTicket();

				ticket.setTicketId(rs.getInt("ticket_id"));
				ticket.setTicketNumber(rs.getString("ticket_number"));
				ticket.setEmployeeId(rs.getInt("employee_id"));
				ticket.setSubject(rs.getString("subject"));
				ticket.setCategory(rs.getString("category"));
				ticket.setDescription(rs.getString("description"));
				ticket.setUrgency(rs.getString("urgency"));

				// Get assigned technician name
				ticket.setTechnicianName(rs.getString("technician_name"));

				// Get technician ID (can be NULL)
				int technicianId = rs.getInt("technician_id");

				if (rs.wasNull()) {
					ticket.setTechnicianId(null);
				} else {
					ticket.setTechnicianId(technicianId);
				}

				ticket.setStatus(rs.getString("status"));

				Timestamp createdAt = rs.getTimestamp("created_at");

				if (createdAt != null) {
					ticket.setCreatedAt(createdAt.toLocalDateTime());
				}

				Timestamp resolvedAt = rs.getTimestamp("resolved_at");

				if (resolvedAt != null) {
					ticket.setResolvedAt(resolvedAt.toLocalDateTime());
				}

				tickets.add(ticket);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return tickets;
	}

	// Create a new support ticket and generate its ticket number
	public boolean createTicket(SupportTicket ticket) {

		String insertSQL = "INSERT INTO support_tickets "
				+ "(employee_id, subject, category, description, urgency, technician_id, status) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?)";

		String updateSQL = "UPDATE support_tickets " + "SET ticket_number = ? WHERE ticket_id = ?";

		try (Connection conn = DBConnection.getConnection()) {

			// Start transaction
			conn.setAutoCommit(false);

			try {

				int ticketId;

				// Step 1: Insert ticket and retrieve generated ticket_id
				try (PreparedStatement ps = conn.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS)) {

					ps.setInt(1, ticket.getEmployeeId());
					ps.setString(2, ticket.getSubject());
					ps.setString(3, ticket.getCategory());
					ps.setString(4, ticket.getDescription());
					ps.setString(5, ticket.getUrgency());

					// Save technician ID or NULL
					if (ticket.getTechnicianId() == null) {
						ps.setNull(6, java.sql.Types.INTEGER);
					} else {
						ps.setInt(6, ticket.getTechnicianId());
					}

					// Initial ticket status
					ps.setString(7, "Open");

					ps.executeUpdate();

					try (ResultSet rs = ps.getGeneratedKeys()) {

						if (rs.next()) {
							ticketId = rs.getInt(1);
						} else {
							throw new Exception("Ticket ID was not generated.");
						}
					}
				}

				// Step 2: Generate formatted ticket number
				String ticketNumber = String.format("TKT-%04d", ticketId);

				// Step 3: Save generated ticket number
				try (PreparedStatement ps = conn.prepareStatement(updateSQL)) {

					ps.setString(1, ticketNumber);
					ps.setInt(2, ticketId);

					ps.executeUpdate();
				}

				// Step 4: Commit transaction
				conn.commit();

				// Update the Java object
				ticket.setTicketId(ticketId);
				ticket.setTicketNumber(ticketNumber);
				ticket.setStatus("Open");

				return true;

			} catch (Exception e) {

				conn.rollback();
				e.printStackTrace();

				return false;
			}

		} catch (Exception e) {

			e.printStackTrace();

			return false;
		}
	}

	public List<SupportTicket> getTicketsByTechnician(int technicianId) {
		List<SupportTicket> tickets = new ArrayList<SupportTicket>();

		String sql = "SELECT * FROM support_tickets WHERE technician_id=?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, technicianId);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				SupportTicket ticket = new SupportTicket();

				ticket.setTicketId(rs.getInt("ticket_id"));
				ticket.setTicketNumber(rs.getString("ticket_number"));
				ticket.setEmployeeId(rs.getInt("employee_id"));
				ticket.setSubject(rs.getString("subject"));
				ticket.setCategory(rs.getString("category"));
				ticket.setDescription(rs.getString("description"));
				ticket.setUrgency(rs.getString("urgency"));

				int assignedTechnicianId = rs.getInt("technician_id");

				if (rs.wasNull()) {
					ticket.setTechnicianId(null);
				} else {
					ticket.setTechnicianId(assignedTechnicianId);
				}
				ticket.setStatus(rs.getString("status"));

				Timestamp createdAt = rs.getTimestamp("created_at");

				if (createdAt != null) {
					ticket.setCreatedAt(createdAt.toLocalDateTime());
				}
				Timestamp resolvedAt = rs.getTimestamp("resolved_at");

				if (resolvedAt != null) {
					ticket.setResolvedAt(resolvedAt.toLocalDateTime());

				}
				tickets.add(ticket);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tickets;
	}

	public List<SupportTicket> getTicketByCategory(int technicianId, String category) {
		List<SupportTicket> tickets = new ArrayList<SupportTicket>();

		String sql = "SELECT * FROM support_tickets WHERE technician_id=? AND category=?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, technicianId);
			ps.setString(2, category);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				SupportTicket ticket = new SupportTicket();

				ticket.setTicketId(rs.getInt("ticket_id"));
				ticket.setTicketNumber(rs.getString("ticket_number"));
				ticket.setEmployeeId(rs.getInt("employee_id"));
				ticket.setSubject(rs.getString("subject"));
				ticket.setCategory(rs.getString("category"));
				ticket.setDescription(rs.getString("description"));
				ticket.setUrgency(rs.getString("urgency"));

				int assignedTechnicianId = rs.getInt("technician_id");

				if (rs.wasNull()) {
					ticket.setTechnicianId(null);
				} else {
					ticket.setTechnicianId(assignedTechnicianId);
				}
				ticket.setStatus(rs.getString("status"));

				Timestamp createdAt = rs.getTimestamp("created_at");

				if (createdAt != null) {
					ticket.setCreatedAt(createdAt.toLocalDateTime());

				}
				Timestamp resolvedAt = rs.getTimestamp("resolved_at");

				if (resolvedAt != null) {
					ticket.setResolvedAt(resolvedAt.toLocalDateTime());

				}
				tickets.add(ticket);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tickets;
	}

	public List<SupportTicket> getTicketsByUrgency(int technicianId, String urgency) {

		List<SupportTicket> tickets = new ArrayList<>();

		String sql = "SELECT * FROM support_tickets " + "WHERE technician_id = ? AND urgency = ?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, technicianId);
			ps.setString(2, urgency);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				SupportTicket ticket = new SupportTicket();

				ticket.setTicketId(rs.getInt("ticket_id"));
				ticket.setTicketNumber(rs.getString("ticket_number"));
				ticket.setEmployeeId(rs.getInt("employee_id"));
				ticket.setSubject(rs.getString("subject"));
				ticket.setCategory(rs.getString("category"));
				ticket.setDescription(rs.getString("description"));
				ticket.setUrgency(rs.getString("urgency"));

				int assignedTechnicianId = rs.getInt("technician_id");

				if (rs.wasNull()) {
					ticket.setTechnicianId(null);
				} else {
					ticket.setTechnicianId(assignedTechnicianId);
				}

				ticket.setStatus(rs.getString("status"));

				Timestamp createdAt = rs.getTimestamp("created_at");

				if (createdAt != null) {
					ticket.setCreatedAt(createdAt.toLocalDateTime());
				}

				Timestamp resolvedAt = rs.getTimestamp("resolved_at");

				if (resolvedAt != null) {
					ticket.setResolvedAt(resolvedAt.toLocalDateTime());
				}

				tickets.add(ticket);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return tickets;
	}

	public List<SupportTicket> getTicketsByStatus(int technicianId, String status) {

		List<SupportTicket> tickets = new ArrayList<>();

		String sql = "SELECT * FROM support_tickets " + "WHERE technician_id = ? AND status = ?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, technicianId);
			ps.setString(2, status);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				SupportTicket ticket = new SupportTicket();

				ticket.setTicketId(rs.getInt("ticket_id"));
				ticket.setTicketNumber(rs.getString("ticket_number"));
				ticket.setEmployeeId(rs.getInt("employee_id"));
				ticket.setSubject(rs.getString("subject"));
				ticket.setCategory(rs.getString("category"));
				ticket.setDescription(rs.getString("description"));
				ticket.setUrgency(rs.getString("urgency"));

				int assignedTechnicianId = rs.getInt("technician_id");

				if (rs.wasNull()) {
					ticket.setTechnicianId(null);
				} else {
					ticket.setTechnicianId(assignedTechnicianId);
				}

				ticket.setStatus(rs.getString("status"));

				Timestamp createdAt = rs.getTimestamp("created_at");

				if (createdAt != null) {
					ticket.setCreatedAt(createdAt.toLocalDateTime());
				}

				Timestamp resolvedAt = rs.getTimestamp("resolved_at");

				if (resolvedAt != null) {
					ticket.setResolvedAt(resolvedAt.toLocalDateTime());
				}

				tickets.add(ticket);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return tickets;
	}

	public SupportTicket getTicketbyId(int ticketId, int technicianId) {
		SupportTicket ticket = null;

		String sql = "SELECT * FROM support_tickets WHERE ticket_id=? AND technician_id=?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, ticketId);
			ps.setInt(2, technicianId);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				ticket = new SupportTicket();

				ticket.setTicketId(rs.getInt("ticket_id"));
				ticket.setTicketNumber(rs.getString("ticket_number"));
				ticket.setEmployeeId(rs.getInt("employee_id"));
				ticket.setSubject(rs.getString("subject"));
				ticket.setCategory(rs.getString("category"));
				ticket.setDescription(rs.getString("description"));
				ticket.setUrgency(rs.getString("urgency"));
				ticket.setStatus(rs.getString("status"));

				int asssignedTechnicianId = rs.getInt("technician_id");

				if (rs.wasNull()) {
					ticket.setTechnicianId(null);
				} else {
					ticket.setTechnicianId(asssignedTechnicianId);
				}

				Timestamp createdAt = rs.getTimestamp("created_at");

				if (createdAt != null) {
					ticket.setCreatedAt(createdAt.toLocalDateTime());

				}
				Timestamp resolvedAt = rs.getTimestamp("resolved_at");

				if (resolvedAt != null) {
					ticket.setResolvedAt(resolvedAt.toLocalDateTime());

				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ticket;
	}

	public boolean updateTicketProgress(int ticketId, int technicianId, String status, String updateNote) {

		String updateTicketSQL = "UPDATE support_tickets SET status = ?, " + "resolved_at = CASE WHEN ? = 'Resolved' "
				+ "THEN CURRENT_TIMESTAMP ELSE NULL END " + "WHERE ticket_id = ? AND technician_id = ?";

		String insertUpdateSQL = "INSERT INTO ticket_updates " + "(ticket_id, update_note, updated_by, updated_at) "
				+ "VALUES (?, ?, ?, CURRENT_TIMESTAMP)";

		Connection con = null;

		try {
			con = DBConnection.getConnection();
			con.setAutoCommit(false);

			// Update ticket status
			try (PreparedStatement ps = con.prepareStatement(updateTicketSQL)) {

				ps.setString(1, status);
				ps.setString(2, status);
				ps.setInt(3, ticketId);
				ps.setInt(4, technicianId);

				int rowsUpdated = ps.executeUpdate();

				if (rowsUpdated == 0) {
					con.rollback();
					return false;
				}
			}

			// Insert technician's progress note
			try (PreparedStatement ps = con.prepareStatement(insertUpdateSQL)) {

				ps.setInt(1, ticketId);
				ps.setString(2, updateNote);
				ps.setInt(3, technicianId);

				ps.executeUpdate();
			}

			con.commit();
			return true;

		} catch (Exception e) {

			e.printStackTrace();

			try {
				if (con != null) {
					con.rollback();
				}
			} catch (Exception rollbackException) {
				rollbackException.printStackTrace();
			}

			return false;

		} finally {

			try {
				if (con != null) {
					con.setAutoCommit(true);
					con.close();
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
	public boolean updateEmployeeResponse(int ticketId,int employeeId,String employeeResponse) {
		String newStatus;
		
		if("Resolved".equals(employeeResponse)) {
			newStatus="Resolved";
		}else if("Still Open".equals(employeeResponse)) {
			newStatus="In Progress";
		}else {
			return false;
		}
		String sql = "UPDATE support_tickets " +
	             "SET employee_response = ?, status = ?, " +
	             "resolved_at = CASE WHEN ? = 'Resolved' " +
	             "THEN CURRENT_TIMESTAMP ELSE NULL END " +
	             "WHERE ticket_id = ? " +
	             "AND employee_id = ? " +
	             "AND status = 'Waiting for User'";	
		
		try(Connection conn=DBConnection.getConnection();
				PreparedStatement ps=conn.prepareStatement(sql)){
			
			ps.setString(1, employeeResponse);
			ps.setString(2, newStatus);
			ps.setString(3,newStatus);
			ps.setInt(4, ticketId);
			ps.setInt(5, employeeId);
			
			return ps.executeUpdate()>0;
		}catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

}
