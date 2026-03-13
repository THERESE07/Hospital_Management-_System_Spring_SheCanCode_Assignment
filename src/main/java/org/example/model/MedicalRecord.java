package org.example.model;

public class MedicalRecord {

    private int id;
    private int patientId;
    private int doctorId;
    private String diagnosis;
    private String treatment;

    public int getId(){return id;}
    public void setId(int id){this.id=id;}

    public int getPatientId(){return patientId;}
    public void setPatientId(int patientId){this.patientId=patientId;}

    public int getDoctorId(){return doctorId;}
    public void setDoctorId(int doctorId){this.doctorId=doctorId;}

    public String getDiagnosis(){return diagnosis;}
    public void setDiagnosis(String diagnosis){this.diagnosis=diagnosis;}

    public String getTreatment(){return treatment;}
    public void setTreatment(String treatment){this.treatment=treatment;}

}