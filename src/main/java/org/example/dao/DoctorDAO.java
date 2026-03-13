package org.example.dao;

import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.example.model.Doctor;

@Repository

public class DoctorDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void addDoctor(Doctor doctor){

        String sql="INSERT INTO doctors(first_name,last_name,specialty,phone_number,email) VALUES(?,?,?,?,?)";

        jdbcTemplate.update(sql,
                doctor.getFirstName(),
                doctor.getLastName(),
                doctor.getSpecialty(),
                doctor.getPhoneNumber(),
                doctor.getEmail());

    }

}