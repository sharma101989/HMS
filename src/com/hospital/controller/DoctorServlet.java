package com.hospital.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.hospital.dao.DoctorDAO;
import com.hospital.model.Doctor;


@WebServlet("/doctor")

public class DoctorServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {
        try {
            String name = req.getParameter("name");
            String specialization = req.getParameter("specialization");

            Doctor d = new Doctor();
            d.setName(name);
            d.setSpecialization(specialization);

            DoctorDAO dao = new DoctorDAO();
            dao.addDoctor(d);
            res.sendRedirect("success.html");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
