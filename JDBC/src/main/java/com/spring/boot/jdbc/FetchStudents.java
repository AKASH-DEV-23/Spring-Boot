package com.spring.boot.jdbc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class FetchStudents {
    public static void main(String[] args) {
        String sql = "SELECT * FROM students";
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                System.out.println(id + " " + name + " " + age);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
