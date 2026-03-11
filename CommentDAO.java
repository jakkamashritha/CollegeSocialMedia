package com.collegesocialmedia.dao;

import java.sql.*;

public class CommentDAO {

    // Add a comment to a post
    public static boolean addComment(int postId, int userId, String content) {
        String sql = "INSERT INTO comments (post_id, user_id, content) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, postId);
            ps.setInt(2, userId);
            ps.setString(3, content);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error adding comment: " + e.getMessage());
            return false;
        }
    }

    // View all comments for a post
    public static String viewCommentsGUI(int postId) {
        StringBuilder sb = new StringBuilder(); // accumulate comments
        String sql = "SELECT c.comment_id, u.username, c.content, c.created_at " +
                     "FROM comments c JOIN users u ON c.user_id=u.user_id " +
                     "WHERE c.post_id=? ORDER BY c.created_at ASC"; // fetch comments by post

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, postId); // set the post ID
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                sb.append("Comment ID: ").append(rs.getInt("comment_id")).append("\n")
                  .append("User: ").append(rs.getString("username")).append("\n")
                  .append("Content: ").append(rs.getString("content")).append("\n")
                  .append("Created at: ").append(rs.getTimestamp("created_at")).append("\n")
                  .append("---------------------------\n");
            }
        
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return sb.toString(); // return the string for GUI display
    }

}
