package com.spring.boot.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BatchExam {
    public static void main(String[] args) {
        String sql = "INSERT INTO students(name, age) VALUES(?, ?)";
        try(Connection conn=DBUtil.getConnection();
            PreparedStatement pstmt=conn.prepareStatement(sql)){
            conn.setAutoCommit(false);
            pstmt.setString(1,"Manish");
            pstmt.setInt(2,18);
            pstmt.addBatch();

            pstmt.setString(1,"tina");
            pstmt.setInt(2,21);
            pstmt.addBatch();

            pstmt.setString(1,"mukul");
            pstmt.setInt(2,18);
            pstmt.addBatch();

            pstmt.executeBatch();
            conn.commit();
            System.out.println("Batch Insert Successful");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
