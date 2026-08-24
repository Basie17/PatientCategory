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
public class PatientManagerTest {
    
    public PatientManagerTest() {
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
     * Test of registerPatient method, of class PatientManager.
     */
    @Test
    public void testRegisterPatientTrue() {
        PatientManager instance = new PatientManager();
        Patient patient = new Patient("T001", "Amara", "Dlamini", 24, "Female", "Asthma", PatientCategory.OUTPATIENT);
        instance.registerPatient(patient);
        Patient result = instance.searchPatient("T001");
        assertTrue(result != null);
    }
    
    @Test
    public void testRegisterPatientFalse() {
        PatientManager instance = new PatientManager();
        Patient result = instance.searchPatient("T999");
        assertFalse(result != null);
    }

    /**
     * Test of searchPatient method, of class PatientManager.
     */
    @Test
    public void testSearchPatientTrue() {
        PatientManager instance = new PatientManager();
        Patient patient = new Patient("T002", "Naledi", "Mokoena", 29, "Female", "Asthma", PatientCategory.OUTPATIENT);
        instance.registerPatient(patient);
        Patient result = instance.searchPatient("T002");
        assertTrue(result != null);
    }

        @Test
    public void testSearchPatientFalse() {
        PatientManager instance = new PatientManager();
        Patient result = instance.searchPatient("T999");
        assertFalse(result != null);
    }
    
    /**
     * Test of updatePatient method, of class PatientManager.
     */
    @Test
    public void testUpdatePatientTrue() {
        PatientManager instance = new PatientManager();
        Patient patient = new Patient("T003", "Lerato", "Ndlovu", 26, "Female", "Flu", PatientCategory.OUTPATIENT);
        instance.registerPatient(patient);
        instance.updatePatient("T003", "Lerato", "Ndlovu", 27, "Female", "Pneumonia", PatientCategory.OUTPATIENT);
        Patient result = instance.searchPatient("T003");
        assertNotNull(result);
        assertTrue(result.getAge() == 27);
        assertTrue(result.getMedicalCondition().equals("Pneumonia"));
    }
    
        @Test
    public void testUpdatePatientFalse() {
        PatientManager instance = new PatientManager();
        Patient result = instance.searchPatient("T999");
        assertFalse(result != null);
    }
    
    /**
     * Test of deletePatient method, of class PatientManager.
     */
    @Test
    public void testDeletePatientTrue() {
        PatientManager instance = new PatientManager();
        Patient patient = new Patient("T004", "Karabo", "Maseko", 32, "Male", "Diabetes", PatientCategory.OUTPATIENT);
        instance.registerPatient(patient);
        instance.deletePatient("T004");
        Patient result = instance.searchPatient("T004");
        assertFalse(result != null);
    }
    
    @Test
    public void testDeletePatientFalse() {
        PatientManager instance = new PatientManager();
        Patient result = instance.searchPatient("T999");
        assertFalse(result != null);
    }    

    /**
     * Test of displayAllPatients method, of class PatientManager.
     */
    @Test
    public void testDisplayAllPatientsTrue() {
        PatientManager instance = new PatientManager();
        Patient patient = new Patient("T005", "Thandi", "Molefe", 30, "Female", "Migraine", PatientCategory.OUTPATIENT);
        instance.registerPatient(patient);
        instance.displayAllPatients();
        assertTrue(instance.getTotalPatients() > 0);
    }
    
        @Test
    public void testDisplayAllPatientsFalse() {
        PatientManager instance = new PatientManager();
        assertFalse(instance.getTotalPatients() > 0);
        instance.displayAllPatients();
    }


    
    /**
     * Test of getTotalPatients method, of class PatientManager.
     */
    @Test
    public void testGetTotalPatientsTrue() {
        PatientManager instance = new PatientManager();
        Patient patient = new Patient("T006", "Neo", "Dube", 22, "Male", "Flu", PatientCategory.OUTPATIENT);
        instance.registerPatient(patient);
        assertEquals(1, instance.getTotalPatients());
    }
    
    @Test
    public void testGetTotalPatientsFalse() {
        PatientManager instance = new PatientManager();
        assertFalse(instance.getTotalPatients() > 0);
    }
   
    @Test
    public void testPreventDuplicatePatientID() {
        PatientManager instance = new PatientManager();
        Patient firstPatient = new Patient("T012", "Anele", "Mokoena", 25, "Female", "Flu", PatientCategory.OUTPATIENT);
        Patient duplicatePatient = new Patient("T012", "Siyabonga", "Ndlovu", 30, "Male", "Asthma", PatientCategory.OUTPATIENT);
        instance.registerPatient(firstPatient);
        instance.registerPatient(duplicatePatient);
        assertEquals(1, instance.getTotalPatients());
        Patient result = instance.searchPatient("T012");
        assertTrue(result != null);
        assertEquals("Anele", result.getFirstName());
    }
    
        @Test
    public void testSortPatientsBySurnameTrue() {
        PatientManager instance = new PatientManager();
        Patient patient1 = new Patient("T013", "Zanele", "Zulu", 25, "Female", "Flu", PatientCategory.OUTPATIENT);
        Patient patient2 = new Patient("T014", "Amahle", "Dlamini", 30, "Female", "Asthma", PatientCategory.OUTPATIENT);
        Patient patient3 = new Patient("T015", "Kabelo", "Mokeona", 28, "Male", "Puenomia", PatientCategory.INPATIENT);
        instance.registerPatient(patient1);
        instance.registerPatient(patient2);
        instance.registerPatient(patient3);
        instance.sortPatientsBySurname();
        assertEquals("Dlamini", instance.getPatient(0).getLastName());
        assertEquals("Mokeona", instance.getPatient(1).getLastName());
        assertEquals("Zulu", instance.getPatient(2).getLastName());
    }
    
        @Test
    public void testSortPatientsBySurnameFalse() {
        PatientManager instance = new PatientManager();
        Patient patient1 = new Patient("T016", "Lebo", "Zulu", 25, "Female", "Flu", PatientCategory.OUTPATIENT);
        Patient patient2 = new Patient("T017", "Neo", "Dlamini", 30, "Male", "Asthma", PatientCategory.OUTPATIENT);
        instance.registerPatient(patient1);
        instance.registerPatient(patient2);
        instance.sortPatientsBySurname();
        assertNotEquals("Zulu", instance.getPatient(0).getLastName());
    }
}
