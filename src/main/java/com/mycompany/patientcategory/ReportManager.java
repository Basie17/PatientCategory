/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patientcategory;

/**
 *
 * @author Student
 */
public class ReportManager {
    
    private PatientManager patientManager;
    private WardManager wardManager;
    
    //constructor
    public ReportManager(PatientManager patientManager, WardManager wardManager) {
        this.patientManager = patientManager;
        this.wardManager = wardManager;
    }
    
    //report shows registered patients
    public void displayAllPatientsReport() {
        System.out.println("\n--- Registered Patients Report ---");
        patientManager.displayAllPatients();
    }
    
    //report shows available beds
    public void displayAvailableBedsReport() {
        System.out.println("\n--- Available Beds Report ---");
        wardManager.displayAvailableBeds();
    }
    
    //report shows occupied beds
    public void displayOccupiedBedsReport() {
        System.out.println("\n--- Occupied Beds Report ---");
        wardManager.displayOccupiedBeds();
    }
    
    //report shows numbers of patients
    public void displayTotalPatientsReport() {
        System.out.println("\n--- Total Registered Patients");
        System.out.println("Total registered patients: " + patientManager.getTotalPatients());
    }
    
    //report shows number occupied beds
    public void displayTotalOccupiedBedsReport() {
        System.out.println("\n--- Total Occupied Beds ---");
        System.out.println("Total occupied beds: " + wardManager.getTotalOccupiedBeds());
    }
    
    //report shows number of beds
    public void displayOccupancyPercentageReport() {
        //get number occupied beds
        int occupiedBeds = wardManager.getTotalOccupiedBeds();
        //get number of beds
        int totalBeds = wardManager.getTotalBeds();
        //calaculate occupancy percent
        double occupancyPercentage = (occupiedBeds * 100.0) / totalBeds;
        System.out.println("\n--- Ward Occupancy Percentage ---");
        System.out.println("Ward occupancy: " + occupancyPercentage + "%");
    }
}
