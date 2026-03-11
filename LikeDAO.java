package com.collegesocialmedia.dao;

import java.sql.*;

public class LikeDAO {

    // Like a post
    public static boolean likePost(int postId, int userId) {
        String sql = "INSERT INTO likes (post_id, user_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, postId);
            ps.setInt(2, userId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error liking post or already liked: " + e.getMessage());
            return false;
        }
    }

    // Count likes for a post
    public static void countLikes(int postId) {
        String sql = "SELECT COUNT(*) AS total_likes FROM likes WHERE post_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, postId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Total Likes: " + rs.getInt("total_likes"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
