/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.patientcategory;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class WardManagerTest {
    
    public WardManagerTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of allocateBed method, of class WardManager.
     */
    @Test
    public void testAllocateBedTrue() {
        WardManager instance = new WardManager();
        Inpatient patient = new Inpatient("T007", "Ayanda", "Dlamini", 28, "Female", "Pneumonia");
        instance.allocateBed(patient);
        assertTrue(instance.getTotalOccupiedBeds() > 0);
    }
    
        @Test
    public void testAllocateBedFalse() {
        WardManager instance = new WardManager();
        Patient patient = new Patient("T008", "Kea", "Molefe", 25, "Female", "Flu", PatientCategory.OUTPATIENT);   
        instance.allocateBed(patient);
        assertFalse(instance.getTotalOccupiedBeds() > 0);
    }

    /**
     * Test of releaseBed method, of class WardManager.
     */
    @Test
    public void testReleaseBedTrue() {
        WardManager instance = new WardManager();
        Inpatient patient = new Inpatient("T009", "Mpho", "Ndlovu", 35, "Male", "Pneumonia");
        instance.allocateBed(patient);
        int occupiedBefore = instance.getTotalOccupiedBeds();
        instance.releaseBed("T009");
        int occupiedAfter = instance.getTotalOccupiedBeds();
        assertTrue(occupiedBefore > occupiedAfter);
    }
    
        @Test
    public void testReleaseBedFalse() {
        WardManager instance = new WardManager();
        int occupiedBefore = instance.getTotalOccupiedBeds();
        instance.releaseBed("T999");
        int occupiedAfter = instance.getTotalOccupiedBeds();
        assertFalse(occupiedBefore > occupiedAfter);
    }
    
        @Test
    public void testPreventOccupiedBed() {
        WardManager instance = new WardManager();
        Inpatient patient1 = new Inpatient("T010", "Lerato", "Molefe", 30, "Female", "Pneumonia");
        Inpatient patient2 = new Inpatient("T011", "Kabelo", "Dube", 40, "Male", "Asthma");
        instance.allocateBed(patient1);
        int occupiedBefore = instance.getTotalOccupiedBeds();
        instance.allocateBed(patient2);
        int occupiedAfter = instance.getTotalOccupiedBeds();
        assertTrue(occupiedAfter > occupiedBefore);
    }

           @Test
    public void testPreventAllocationWhenWardIsFull() {
        WardManager instance = new WardManager();
        for (int i = 1; i <= 20; i++) {
            Inpatient patient = new Inpatient("FULL" + i, "Patient" + i, "Test", 30, "Male", "General");
            instance.allocateBed(patient);
        }
        assertEquals(20, instance.getTotalOccupiedBeds());
        Inpatient extraPatient = new Inpatient("FULL", "Extra", "Patient", 30, "Female", "General");
        instance.allocateBed(extraPatient);
        assertEquals(20, instance.getTotalOccupiedBeds());
    } 
    
    /**
     * Test of displayWardLayout method, of class WardManager.
     */
    @Test
    public void testDisplayWardLayoutTrue() {
        WardManager instance = new WardManager();
        Inpatient patient1 = new Inpatient("T010", "Lerato", "Molefe", 30, "Female", "Pneumonia");
        Inpatient patient2 = new Inpatient("T011", "Kabelo", "Dube", 40, "Male", "Asthma");
        instance.allocateBed(patient1);
        int occupiedBefore = instance.getTotalOccupiedBeds();
        instance.allocateBed(patient2);
        int occupiedAfter = instance.getTotalOccupiedBeds();
        assertTrue(occupiedAfter > occupiedBefore);
    }
    
        @Test
    public void testDisplayWardLayoutFalse() {
        WardManager instance = new WardManager();
        Inpatient patient1 = new Inpatient("T010", "Lerato", "Molefe", 30, "Female", "Pneumonia");
        instance.displayWardLayout();

    }
}
