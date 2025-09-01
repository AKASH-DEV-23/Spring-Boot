package com.spring.boot.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteStudent {
    public static void main(String[] args) {
        String sql = "DELETE FROM students WHERE id=?";
        try(Connection conn=DBUtil.getConnection();
            PreparedStatement pstmt=conn.prepareStatement(sql)){
            pstmt.setInt(1,1);
            pstmt.executeUpdate();
            System.out.println("Record deleted successfully");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
