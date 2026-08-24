/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patientcategory;

/**
 *
 * @author Student
 */
public class WardManager {
    
    //ward contains 20 beds
    private Bed[] beds = new Bed[20];
    
    //constructor
    public WardManager() {
        for (int i = 0; i < beds.length; i++) {
            //bed id
            String bedId = String.format("B%02d",i + 1);
            //creates new bed
            beds[i] = new Bed(bedId);
        }
    }
    
    //allocates bed to inpatient
    public void allocateBed(Patient patient) {
        if (!(patient instanceof Inpatient)) {
            System.out.println("Only inpatients can be allocated a bed.");
            return;
        }
        
        //searches all 20 beds
        for (Bed bed : beds) {
            if (!bed.isOccupied()) {
                bed.allocateBed(patient);
                System.out.println("Bed " + bed.getBedId() + " allocated to " + patient.getFirstName() + " " + patient.getLastName());
                return;
            }
        }
        System.out.println("No beds are available.");
    }
    
    //releases bed when patient discharged
    public void releaseBed(String patientId) {
        for (Bed bed : beds) {
            if (bed.isOccupied()) {
                bed.releaseBed();
                System.out.println("Bed " + bed.getBedId() + " has been released.");
                return;
            }
        }
    
        System.out.println("Patient is not occupying a bed.");
    }
    
    //shows ward layout
    public void displayWardLayout() {
        System.out.printf("%-5s %-5s %-5s %-5s %-5s%n",
        beds[0].getBedId(),
        beds[1].getBedId(),
        beds[2].getBedId(),
        beds[3].getBedId(),
        beds[4].getBedId());
        
         System.out.printf("%-5s %-5s %-5s %-5s %-5s%n",
        beds[5].getBedId(),
        beds[6].getBedId(),
        beds[7].getBedId(),
        beds[8].getBedId(),
        beds[9].getBedId());
         
          System.out.printf("%-5s %-5s %-5s %-5s %-5s%n",
        beds[10].getBedId(),
        beds[11].getBedId(),
        beds[12].getBedId(),
        beds[13].getBedId(),
        beds[14].getBedId());
          
           System.out.printf("%-5s %-5s %-5s %-5s %-5s%n",
        beds[15].getBedId(),
        beds[16].getBedId(),
        beds[17].getBedId(),
        beds[18].getBedId(),
        beds[19].getBedId());
    }
    
    //shows available beds
    public void displayAvailableBeds() {
        System.out.println("\n--- Available Beds ---");
        for (Bed bed : beds) {
            if (!bed.isOccupied()) {
            System.out.println(bed.getBedId());
        }
    }
}
    
    //shows occupied beds
    public void displayOccupiedBeds() {
        System.out.println("\n--- Occupied Beds ---");
        for (Bed bed : beds) {
            if (bed.isOccupied()) {
                System.out.println(bed);
            }
        }
    }
    
    //returns number occupied beds
    public int getTotalOccupiedBeds() {
        int count =0;
        for (Bed bed : beds) {
            if (bed.isOccupied()) {
                count++;
            }
        }
        return count;
    }
    
    //return number of beds
    public int getTotalBeds() {
        return beds.length;
    }
}