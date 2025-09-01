package com.spring.boot.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://db.tjxaldsmnvaydfeopuaa.supabase.co:5432/postgres?sslmode=require";
        String user="postgres";
        String password="WoPHc28GMyr6PcxK";
        String createTableSQL = """
                CREATE TABLE IF NOT EXISTS students (
                    id SERIAL PRIMARY KEY,
                    name VARCHAR(100) NOT NULL,
                    age INT,
                    enrolled_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                );
                """;
        try(Connection con= DriverManager.getConnection(url,user,password)){
                System.out.println("Connection Successful");
                Statement st=con.createStatement();
                st.executeUpdate(createTableSQL);
                System.out.println("Table Created");
                String sql = "INSERT INTO students (id, name, age) VALUES (1, 'Akash', 22)";
                int rows = st.executeUpdate(sql);
                System.out.println(rows + " row(s) inserted.");
                st.close();
                con.close();
        }catch(Exception e) {
            e.printStackTrace();
        }
    }
}
