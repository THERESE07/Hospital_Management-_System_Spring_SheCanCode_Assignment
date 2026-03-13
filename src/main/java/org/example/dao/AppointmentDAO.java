package org.example.dao;

import org.example.model.Appointment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository

public class AppointmentDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void createAppointment(Appointment appointment){

        String sql = "INSERT INTO appointments(doctor_id, patient_id, appointment_date, status) VALUES(?,?,?,?)";

        jdbcTemplate.update(
                sql,
                appointment.getDoctorId(),
                appointment.getPatientId(),
                appointment.getAppointmentDate(),
                appointment.getStatus()
        );

    }

    public void updateAppointmentStatus(int appointmentId, String status){

        String sql="UPDATE appointments SET status=? WHERE id=?";

        jdbcTemplate.update(sql,status,appointmentId);

    }

    public int countAppointmentsByDoctor(int doctorId){

        String sql="SELECT COUNT(*) FROM appointments WHERE doctor_id=?";

        return jdbcTemplate.queryForObject(sql,Integer.class,doctorId);

    }

}