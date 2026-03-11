package com.collegesocialmedia.dao;
import java.sql.*;
public class FollowDAO {
    // Follow another user
    public static boolean followUser(int followerId, int followeeId) {
        if (followerId == followeeId) {
            System.out.println("You cannot follow yourself!");
            return false;
        }
        String sql = "INSERT INTO follows (follower_id, followee_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, followerId);
            ps.setInt(2, followeeId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error following user or already following: " + e.getMessage());
            return false;
        }
    }
    // View followers of a user
    public static void viewFollowers(int userId) {
        String sql = "SELECT u.username FROM follows f JOIN users u ON f.follower_id=u.user_id WHERE f.followee_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            System.out.println("Followers:");
            while (rs.next()) {
                System.out.println(rs.getString("username"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View users that the current user is following
    public static void viewFollowing(int userId) {
        String sql = "SELECT u.username FROM follows f JOIN users u ON f.followee_id=u.user_id WHERE f.follower_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            System.out.println("Following:");
            while (rs.next()) {
                System.out.println(rs.getString("username"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
