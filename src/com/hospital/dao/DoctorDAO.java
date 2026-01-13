package com.hospital.dao;

import java.sql.*;
import java.util.*;
import com.hospital.model.Doctor;

public class DoctorDAO {
    Connection conn;

    public DoctorDAO() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_db", "root", "123456");
    }

    public void addDoctor(Doctor d) throws Exception {
        String sql = "INSERT INTO doctor (name, specialization) VALUES (?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, d.getName());
        ps.setString(2, d.getSpecialization());
        ps.executeUpdate();
    }

    public List<Doctor> getAllDoctors() throws Exception {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT * FROM doctor";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Doctor d = new Doctor();
            d.setId(rs.getInt("id"));
            d.setName(rs.getString("name"));
            d.setSpecialization(rs.getString("specialization"));
            list.add(d);
        }
        return list;
    }
}
