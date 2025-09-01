package com.spring.boot.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class Insert {
    public static void main(String[] args) {
        String sql = "INSERT INTO students (name,age) VALUES(?,?)";

        try(Connection conn=DBUtil.getConnection();
            PreparedStatement pstmt=conn.prepareStatement(sql)){
            pstmt.setString(1,"John");
            pstmt.setInt(2,20);
            pstmt.executeUpdate();
            System.out.println("Record inserted successfully");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
