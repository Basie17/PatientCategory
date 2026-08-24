/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patientcategory;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class Main {
   
    public static void main(String[] args) {
        
        //patientmanager object
        PatientManager patientManager = new PatientManager();
        WardManager wardManager = new WardManager();
        
        //report manager
        ReportManager reportManager = new ReportManager(patientManager, wardManager);
        
        Scanner input = new Scanner(System.in);
        
        int choice;
        
        do{
            System.out.println("\n==== HOSPITAL MANAGEMENT SYSTEM ====");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Display All Patients");
            System.out.println("6. Allocate Bed");
            System.out.println("7. Release Bed");
            System.out.println("8. Display Ward Layout");
            System.out.println("9. Display Available Beds");
            System.out.println("10. Display Occupied Beds");
            System.out.println("11. Display Reports");
            System.out.println("0. Exit");
            
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();
            
            switch (choice) {
                case 1: 
                    System.out.print("Enter patient ID: ");
                    String patientId = input.nextLine();
                    
                    System.out.print("Enter first name: ");
                    String firstName = input.nextLine();
                    
                    System.out.print("Enter last name: ");
                    String lastName = input.nextLine();
                    
                    System.out.print("Enter age: ");
                    int age = input.nextInt();
                    input.nextLine();
                    
                    System.out.print("Enter gender: ");
                    String gender = input.nextLine();
                    
                    System.out.print("Enter medical condition: ");
                    String medicalCondition = input.nextLine();
                    
                    System.out.println("Choose patient category:");
                    System.out.println("1. Inpatient");
                    System.out.println("2. Outpatient");
                    System.out.println("3. Emergency");
                    
                    System.out.print("Enter category: ");
                    int categoryChoice = input.nextInt();
                    input.nextLine();
                    
                    PatientCategory category = null;
                    
                    if (categoryChoice == 1) {
                        category = PatientCategory.INPATIENT;
                    } else if (categoryChoice == 2) {
                        category = PatientCategory.OUTPATIENT;
                    } else if (categoryChoice == 3 ) {
                        category = PatientCategory.EMERGENCY;
                    } else {
                        System.out.println("Invalid category.");
                    }
                    
                    Patient newPatient;
                    if (category == PatientCategory.INPATIENT) {
                        newPatient = new Inpatient(patientId, firstName, lastName, age, gender, medicalCondition);
                    } else {
                        newPatient = new Patient (patientId, firstName, lastName, age, gender, medicalCondition, category);
                    }
                    
                    patientManager.registerPatient(newPatient);
                break;
                
                case 2:
                    System.out.print("Enter patient ID to seacrh: ");
                    String searchId = input.nextLine();
                    
                    Patient foundPatient = patientManager.searchPatient(searchId);
                    
                    if (foundPatient != null) {
                        System.out.println("\nPatient found:");
                        System.out.println(foundPatient);
                    } else {
                        System.out.println("Patient not found.");
                    }
                break;
                
                case 3:
                System.out.print("Enetr patient ID to update: ");
                String updateId = input.nextLine();
                
                Patient patientToUpdate = patientManager.searchPatient(updateId);
                
                if (patientToUpdate != null) {
                    
                    System.out.print("Enter new first name: ");
                    String newFirstName = input.nextLine();
                    
                    System.out.print("Enter new last name: ");
                    String newLastName = input.nextLine();
                    
                    System.out.print("Enter new age: ");
                    int newAge = input.nextInt();
                    input.nextLine();
                    
                    System.out.print("Enter new gender: ");
                    String newGender = input.nextLine();
                    
                    System.out.print("Enter new medical condition: ");
                    String newCondition = input.nextLine();
                    
                    patientToUpdate.setFirstName(newFirstName);
                    patientToUpdate.setLastName(newLastName);
                    patientToUpdate.setAge(newAge);
                    patientToUpdate.setGender(newGender);
                    patientToUpdate.setMedicalCondition(newCondition);
                    
                    System.out.println("Patient details updated successfully.");
                } else {
                    System.out.println("Patient not found.");
                }
                break;
                
                case 4:
                    System.out.print("Enter patient ID to delete: ");
                String deleteId = input.nextLine();
                
                Patient patientToDelete = patientManager.searchPatient(deleteId);
                
                if (patientToDelete !=null) {
                    patientManager.deletePatient(deleteId);
                    System.out.println("Patient deleted successfully.");
                } else {
                    System.out.println("Patient not found.");
                }
                break;
                
                case 5:
                    System.out.println("\n--- All Registered Patients ---");
                    patientManager.displayAllPatients();
                break;
                
                case 6:
                    System.out.print("Enter patient ID for bed allocation: ");
                    String allocationId = input.nextLine();
                    
                    Patient patientForBed = patientManager.searchPatient(allocationId);
                    
                    if (patientForBed != null) {
                        wardManager.allocateBed(patientForBed);
                    } else {
                        System.out.println("Patient not found.");
                    }
                break;
                
                case 7:
                    System.out.print("Enter patient ID to release the bed: ");
                    String releaseId = input.nextLine();
                    
                    wardManager.releaseBed(releaseId);
                break;
                
                case 8:
                    wardManager.displayWardLayout();
                break;
                
                case 9:
                    wardManager.displayAvailableBeds();
                break;
                
                case 10:
                    wardManager.displayOccupiedBeds();
                break;
                
                case 11:
                    System.out.println("\n==== HOSPITAL REPORTS ====");
                    reportManager.displayAllPatientsReport();
                    reportManager.displayAvailableBedsReport();
                    reportManager.displayOccupiedBedsReport();
                    reportManager.displayTotalPatientsReport();
                    reportManager.displayTotalOccupiedBedsReport();
                    reportManager.displayOccupancyPercentageReport();
                break;
                
                case 0: System.out.println("Thank you for using the Hospital Management System.");
                break;
                
                default:System.out.println("Invaild choice. Please try again.");
            }
        } while (choice != 0);
        
        input.close();
    }
}
