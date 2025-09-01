package com.spring.boot.jdbc;

import java.sql.Connection;
import java.sql.Statement;

public class Transaction {
    public static void main(String[] args) {
        String insert1 = "INSERT INTO students(name, age) VALUES('John', 25)";
        String insert2 = "INSERT INTO students(name, age) VALUES('Alice', 20)";

        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement()) {
            conn.setAutoCommit(false);
            stmt.executeUpdate(insert1);
            stmt.executeUpdate(insert2);
            conn.commit();
            System.out.println("Transaction Successful");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
