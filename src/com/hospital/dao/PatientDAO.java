package com.hospital.dao;

import java.sql.*;
import com.hospital.model.Patient;

public class PatientDAO {
    String dbURL = "jdbc:mysql://localhost:3306/hospital_db";
    String username = "root";
    String password = "123456";

    public void insertPatient(Patient p) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(dbURL, username, password);

        String sql = "INSERT INTO patient (name, age, gender, address) VALUES (?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, p.getName());
        stmt.setInt(2, p.getAge());
        stmt.setString(3, p.getGender());
        stmt.setString(4, p.getAddress());

        stmt.executeUpdate();
        conn.close();
    }
}
