package com.hospital.controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.hospital.model.Patient;
import com.hospital.dao.PatientDAO;

public class PatientServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        String gender = request.getParameter("gender");
        String address = request.getParameter("address");

        Patient p = new Patient();
        p.setName(name);
        p.setName(age);
        p.setGender(gender);
        p.setAddress(address);

        try {
            PatientDAO dao = new PatientDAO();
            dao.insertPatient(p);
            response.sendRedirect("success.html");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
