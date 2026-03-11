package com.collegesocialmedia.dao;

import java.sql.*;

public class PostDAO {

    public static boolean createPost(int userId, String content) {
        String sql = "INSERT INTO posts (user_id, content) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, content);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public static String viewAllPostsGUI() {
        StringBuilder sb = new StringBuilder(); // StringBuilder to accumulate all posts
        String sql = "SELECT p.post_id, u.username, p.content, p.created_at " +
                     "FROM posts p JOIN users u ON p.user_id=u.user_id " +
                     "ORDER BY p.created_at DESC"; // fetch posts with usernames

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                sb.append("Post ID: ").append(rs.getInt("post_id")).append("\n")
                  .append("User: ").append(rs.getString("username")).append("\n")
                  .append("Content: ").append(rs.getString("content")).append("\n")
                  .append("Created at: ").append(rs.getTimestamp("created_at")).append("\n")
                  .append("---------------------------\n");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return sb.toString(); // return the whole formatted string
    }

}

