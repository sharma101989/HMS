package com.hospital.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.hospital.dao.AppointmentDAO;
import com.hospital.model.Appointment;

@WebServlet("/appointment")
public class AppointmentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int patientId = Integer.parseInt(request.getParameter("patientId"));
            int doctorId = Integer.parseInt(request.getParameter("doctorId"));
            String date = request.getParameter("date");

            Appointment a = new Appointment();
            a.setPatientId(patientId);
            a.setDoctorId(doctorId);
            a.setDate(date);

            AppointmentDAO dao = new AppointmentDAO();
            dao.bookAppointment(a);

            response.sendRedirect("success.html");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Appointment Booking Failed: " + e.getMessage());
        }
    }
}
