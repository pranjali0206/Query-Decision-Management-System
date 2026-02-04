package models;
import utils.DBConnect;
import java.util.*;
import java.sql.*;

public class TicketDao {

  // a) fetch **unassigned** tickets:
  public static List<Ticket> getUnassignedTickets() {
    List<Ticket> list = new ArrayList<>();
    String sql =
      "SELECT t.ticket_id, t.title, c.name AS categoryName, s.status_name, t.created_at, t.updated_at " +
      "FROM tickets t " +
      "JOIN categories c ON c.category_id = t.category_id " +
      "JOIN ticket_statuses s ON s.status_id = t.status_id " +
      "WHERE t.agent_id IS NULL AND s.status_name IN ('OPEN', 'IN_PROGRESS') " +
      "ORDER BY t.created_at DESC";
    try (Connection conn = DBConnect.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
      while (rs.next()) {
        Ticket t = new Ticket();
        t.setTicketId(rs.getInt("ticket_id"));
        t.setTitle(rs.getString("title"));
        t.setCategoryName(rs.getString("categoryName"));
        t.setStatusName(rs.getString("status_name"));
        t.setCreatedAt(rs.getTimestamp("created_at"));
        t.setUpdatedAt(rs.getTimestamp("updated_at"));
        list.add(t);
      }
    } catch (SQLException x) { x.printStackTrace(); }
    return list;
  }

  // b) fetch tickets assigned to a given agent:
  public static List<Ticket> getTicketsByAgent(int agentId) {
    List<Ticket> list = new ArrayList<>();
    String sql =
      "SELECT t.ticket_id, t.title, c.name AS categoryName, s.status_name, t.updated_at " +
      "FROM tickets t " +
      "JOIN categories c ON c.category_id = t.category_id " +
      "JOIN ticket_statuses s ON s.status_id = t.status_id " +
      "WHERE t.agent_id = ? " +
      "ORDER BY t.updated_at DESC";
    try (Connection conn = DBConnect.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, agentId);
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          Ticket t = new Ticket();
          t.setTicketId(rs.getInt("ticket_id"));
          t.setTitle(rs.getString("title"));
          t.setCategoryName(rs.getString("categoryName"));
          t.setStatusName(rs.getString("status_name"));
          t.setUpdatedAt(rs.getTimestamp("updated_at"));
          list.add(t);
        }
      }
    } catch (SQLException x) { x.printStackTrace(); }
    return list;
  }

  // c) Fetch full ticket + comments for detail view:
  public static Ticket getFullTicket(int ticketId) {
    String sql =
      "SELECT t.*, u.name AS creatorName, c.name AS categoryName, s.status_name " +
      "FROM tickets t " +
      "JOIN users u ON u.user_id = t.user_id " +
      "JOIN categories c ON c.category_id = t.category_id " +
      "JOIN ticket_statuses s ON s.status_id = t.status_id " +
      "WHERE t.ticket_id = ?";
    try (Connection conn = DBConnect.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, ticketId);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
          Ticket t = new Ticket();
          t.setTicketId(rs.getInt("ticket_id"));
          t.setTitle(rs.getString("title"));
          t.setDescription(rs.getString("description"));
          t.setUserId(rs.getInt("user_id"));
          t.setAgentId(rs.getInt("agent_id"));
          t.setCategoryName(rs.getString("categoryName"));
          t.setStatusName(rs.getString("status_name"));
          t.setCreatedAt(rs.getTimestamp("created_at"));
          t.setUpdatedAt(rs.getTimestamp("updated_at"));
          return t;
        }
      }
    } catch (SQLException x) { x.printStackTrace(); }
    return null;
  }

  // d) Agent takes ownership of a ticket:
  public static boolean assignAgent(int ticketId, int agentId) {
    String sql = "UPDATE tickets SET agent_id=?, status_id=(SELECT status_id FROM ticket_statuses WHERE status_name='IN_PROGRESS') WHERE ticket_id=? AND agent_id IS NULL";
    try (Connection conn = DBConnect.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, agentId);
      ps.setInt(2, ticketId);
      return (ps.executeUpdate() == 1);
    } catch (SQLException x) { x.printStackTrace(); }
    return false;
  }

  // e) Add agent reply/comment:
  public static boolean addComment(int ticketId, int userId, String message, String newStatus) {
    String insertComment = "INSERT INTO ticket_comments(ticket_id, user_id, message) VALUES(?,?,?)";
    String updateStatus = "UPDATE tickets SET status_id=(SELECT status_id FROM ticket_statuses WHERE status_name=?) WHERE ticket_id=?";
    try (Connection conn = DBConnect.getConnection()) {
      conn.setAutoCommit(false);
      try (PreparedStatement p1 = conn.prepareStatement(insertComment);
           PreparedStatement p2 = conn.prepareStatement(updateStatus)) {
        p1.setInt(1, ticketId);
        p1.setInt(2, userId);
        p1.setString(3, message);
        p1.executeUpdate();

        p2.setString(1, newStatus);
        p2.setInt(2, ticketId);
        p2.executeUpdate();

        conn.commit();
        return true;
      }
    } catch (SQLException x) {
      x.printStackTrace();
      return false;
    }
  }
}
