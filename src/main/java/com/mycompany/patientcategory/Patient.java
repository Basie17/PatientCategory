/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patientcategory;

/**
 *
 * @author Student
 */
public class Patient {
    
    //Storing patient information!!!!!to be changed!!!!!!!!!!!!!!!!!!!!1
    private String patientId;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String medicalCondition;
    private PatientCategory patientCategory;
    
    //Constructor
    public Patient (String patientId, String firstName, String lastName, int age, String gender, String medicalCondition, PatientCategory patientCategory) {
        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.medicalCondition = medicalCondition;
        this.patientCategory = patientCategory;
    }
    
    //getter for patient ID
    public String getPatientId() {
        return patientId;
    }
    
    //setter for patient ID
    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }
    
    //getter for first name
    public String getFirstName() {
        return firstName;
    }
    
    //setter for first name
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    //getter for last name
    public String getLastName() {
        return lastName;
    }
    
    //setter for last name
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    //getter for age
    public int getAge(){
        return age;
    }
    
    //setter for age
    public void setAge(int age) {
        this.age = age;
    }
    
    //getter for gender
    public String getGender() {
        return gender;
    }
    
    //setter for gender
    public void setGender(String gender) {
        this.gender = gender;
    }
    
    //getter for medical condition
    public String getMedicalCondition() {
        return medicalCondition;
    }
    
    //setter for medical condition
    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition = medicalCondition;
    }
    
    //getter for patient category
    public PatientCategory getPatientCategory() {
        return patientCategory;
    }
    
    //setter for patient category
    public void setPatientCategory(PatientCategory patientCategory) {
        this.patientCategory = patientCategory;
    }
    
    //displays all patient information
    public String toString() {
        return "Patient ID: " + patientId + ", First Name: " + firstName + ", Last Name: " + lastName + ", Age: " + age + ", Gender: " + gender + ", Medical Condition: " + medicalCondition + ", Patient Category: " + patientCategory;
    }
}
