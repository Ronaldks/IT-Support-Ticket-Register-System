
package com.mvc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mvc.model.TicketUpdate;
import com.mvc.util.DBConnection;

public class TicketUpdateDAO {

	public boolean addTicketUpdate(TicketUpdate update) {

		String sql = "INSERT INTO ticket_updates " + "(ticket_id, update_note, updated_by) " + "VALUES (?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, update.getTicketId());
			ps.setString(2, update.getUpdateNote());

			if (update.getUpdatedBy() != null) {
				ps.setInt(3, update.getUpdatedBy());
			} else {
				ps.setNull(3, java.sql.Types.INTEGER);
			}

			return ps.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	public List<TicketUpdate> getUpdatesByTicketId(int ticketId) {

		List<TicketUpdate> updates = new ArrayList<>();

		String sql = "SELECT * FROM ticket_updates " + "WHERE ticket_id = ? " + "ORDER BY updated_at DESC";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, ticketId);

			try (ResultSet rs = ps.executeQuery()) {

				while (rs.next()) {

					TicketUpdate update = new TicketUpdate();

					update.setUpdateId(rs.getInt("update_id"));
					update.setTicketId(rs.getInt("ticket_id"));
					update.setUpdateNote(rs.getString("update_note"));

					int updatedBy = rs.getInt("updated_by");

					if (rs.wasNull()) {
						update.setUpdatedBy(null);
					} else {
						update.setUpdatedBy(updatedBy);
					}

					java.sql.Timestamp timestamp = rs.getTimestamp("updated_at");

					if (timestamp != null) {
						update.setUpdatedAt(timestamp.toLocalDateTime());
					}

					updates.add(update);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return updates;
	}

}
