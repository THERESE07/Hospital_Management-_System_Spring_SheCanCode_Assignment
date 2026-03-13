package org.example.util;

import org.example.config.AppConfig;
import org.example.model.Doctor;
import org.example.service.DoctorService;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

    public static void main(String[] args){

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        DoctorService service = context.getBean(DoctorService.class);

        Doctor doctor = new Doctor();

        doctor.setFirstName("John");
        doctor.setLastName("Doe");
        doctor.setSpecialty("Cardiology");
        doctor.setPhoneNumber("078888888");
        doctor.setEmail("john@gmail.com");

        service.createDoctor(doctor);

        System.out.println("Doctor inserted successfully");

    }

}