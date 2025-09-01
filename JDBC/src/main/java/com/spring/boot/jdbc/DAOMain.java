package com.spring.boot.jdbc;

import java.sql.SQLException;

public class DAOMain {
    public static void main(String[] args) throws SQLException {
        StudentDAO dao = new StudentDAO();

        Student s = new Student();
        s.setName("Tom");
        s.setAge(40);
        dao.insert(s);
        dao.getAll().forEach(st ->
                System.out.println(st.getId() + " | " + st.getName() + " | " + st.getAge()));
    }
}
