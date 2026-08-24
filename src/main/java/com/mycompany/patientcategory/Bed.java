/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patientcategory;

/**
 *
 * @author Student
 */
public class Bed {
    
    private String bedId;
    private boolean occupied;
    private Patient patient;
    
    //constructor
    public Bed(String bedId) {
        this.bedId = bedId;
        this.occupied = false;
        this.patient = null;
        
    }
        
    //returns bed id
      public String getBedId() {
        return bedId;
      }
      
      //checks if bed occupied
      public boolean isOccupied() {
          return occupied;
      }
      
      //returns patient using bed
      public Patient getPatient() {
          return patient;
      }
      
      //allocates beds
     public void allocateBed(Patient patient) {
         this.patient = patient;
         this.occupied = true;
     }
     
     //releases bed when discharged
     public void releaseBed() {
         this.patient = null;
         this.occupied = false;
     }
     
     //shows bed info
     public String toString() {
         if (occupied) {
             return bedId + " - Occupied by " + patient.getFirstName() + " " + patient.getLastName();
         } else {
             return bedId + " - Available";
         }
     }
}
