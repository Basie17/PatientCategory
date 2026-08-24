/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patientcategory;

import java.util.ArrayList;

/**
 *
 * @author Student
 */
public class PatientManager {
    
    private ArrayList<Patient> patients = new ArrayList<>();
    
    //register patient
    public void registerPatient(Patient patient) {
        if (searchPatient(patient.getPatientId()) != null) {
            System.out.println("Patient ID already exists.");
            return;
        }
        patients.add(patient);
        System.out.println("Patient registered successfully.");
    }
    
    //search patient
    public Patient searchPatient(String patientId) {
        for (Patient patient : patients) {
            if (patient.getPatientId().equals(patientId)) {
            return patient;
        }
        }
        return null;
    }
    
    //delete patient
    public void deletePatient(String patientId) {
        Patient patient = searchPatient(patientId);
        if (patient != null) {
            patients.remove(patient);
            System.out.println("Patient deleted successfully.");
        } else {
            System.out.println("Patient not found.");
        }
    }
    
    //display patients
    public void displayAllPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients are registered.");
            return;
        }
        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }
    
    //update patient
    public void updatePatient(String patientId, String firstName, String lastName, int age, String gender, String medicalCondition, PatientCategory patientCategory) {
       Patient patient = searchPatient(patientId);
       if (patient != null) {
           patient.setFirstName(firstName);
           patient.setLastName(lastName);
           patient.setAge(age);
           patient.setGender(gender);
           patient.setMedicalCondition(medicalCondition);
           patient.setPatientCategory(patientCategory);
           System.out.println("Patient updated successfully.");
       } else {
           System.out.println("Patient not found.");
       }
    }
    
    //total patients
    public int getTotalPatients() {
        return patients.size();
    }
    
    public void sortPatientsBySurname() {
        for(int i = 0; i < patients.size() - 1; i++) {
            for (int j = 0; j < patients.size() - 1 - i; j++) {
                Patient firstPatient = patients.get(j);
                Patient secondPatient = patients.get(j + 1);
                String firstSurname = patients.get(j).getLastName();
                String secondSurname = patients.get(j + 1).getLastName();
           if (firstSurname.compareToIgnoreCase(secondSurname) > 0) {
               patients.set(j, secondPatient);
               patients.set(j + 1, firstPatient);
               
           }
        }
    }
  }
    
    public Patient getPatient(int index) {
        return patients.get(index);
    }
}
