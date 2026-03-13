package org.example.dao;

import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.example.model.Patient;

@Repository

public class PatientDAO {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public void addPatient(Patient patient){

        String sql="INSERT INTO patients(first_name,last_name,gender,phone_number,email) VALUES(?,?,?,?,?)";

        jdbcTemplate.update(sql,
                patient.getFirstName(),
                patient.getLastName(),
                patient.getGender(),
                patient.getPhoneNumber(),
                patient.getEmail());

    }

}