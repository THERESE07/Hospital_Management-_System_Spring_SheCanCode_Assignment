package org.example.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.example.dao.DoctorDAO;
import org.example.model.Doctor;

@Service

public class DoctorService {

    @Autowired
    DoctorDAO doctorDAO;

    public void createDoctor(Doctor doctor){
        doctorDAO.addDoctor(doctor);
    }

}