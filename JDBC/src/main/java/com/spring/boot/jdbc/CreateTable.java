package com.spring.boot.jdbc;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable {
    public static void main(String[] args) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS students (" +
                "id SERIAL PRIMARY KEY, " +
                "name VARCHAR(100), " +
                "age INT)";
        try(Connection conn=DBUtil.getConnection();
        Statement stmt=conn.createStatement()){
            stmt.executeUpdate(sql);
            System.out.println("Table created successfully");

        }catch(Exception e){
            e.printStackTrace();
        }
    }


}