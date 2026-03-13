package org.example.dao;

import org.example.model.MedicalRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository

public class MedicalRecordDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void addMedicalRecord(MedicalRecord record){

        String sql="INSERT INTO medical_records(patient_id,doctor_id,diagnosis,treatment) VALUES(?,?,?,?)";

        jdbcTemplate.update(
                sql,
                record.getPatientId(),
                record.getDoctorId(),
                record.getDiagnosis(),
                record.getTreatment()
        );

    }

    public int countRecordsByPatient(int patientId){

        String sql="SELECT COUNT(*) FROM medical_records WHERE patient_id=?";

        return jdbcTemplate.queryForObject(sql,Integer.class,patientId);

    }

}