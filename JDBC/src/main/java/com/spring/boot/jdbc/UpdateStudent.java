package com.spring.boot.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateStudent {
    public static void main(String[] args) {
        String sql = "UPDATE students SET name=? WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "Unknown");
            pstmt.setInt(2, 1);
            pstmt.executeUpdate();
            System.out.println("Record updated successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
