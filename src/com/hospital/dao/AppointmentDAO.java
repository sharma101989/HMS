package com.hospital.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import com.hospital.model.Appointment;

public class AppointmentDAO {
    String jdbcURL = "jdbc:mysql://localhost:3306/hospital_db";
    String jdbcUsername = "root";
    String jdbcPassword = "123456";  // Change this

    public void bookAppointment(Appointment a) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);

        String sql = "INSERT INTO appointment (patient_id, doctor_id, date) VALUES (?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, a.getPatientId());
        stmt.setInt(2, a.getDoctorId());
        stmt.setString(3, a.getDate());

        stmt.executeUpdate();
        conn.close();
    }
}
