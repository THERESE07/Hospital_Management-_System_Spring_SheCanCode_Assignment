package org.example.service;

import org.example.dao.PatientDAO;
import org.example.model.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class PatientService {

    @Autowired
    private PatientDAO patientDAO;

    public void createPatient(Patient patient){

        patientDAO.addPatient(patient);

    }

}