package edu.sc.csce747.MeetingPlanner;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OrganizationTest {
    
    private Organization org;
    
    @BeforeEach
    public void setUp() {
        org = new Organization();
    }
    
    @Test
    public void testOrganizationInitialization() {
        assertEquals(5, org.getEmployees().size());
        assertEquals(5, org.getRooms().size());
        
        assertTrue(org.getEmployees().stream().anyMatch(p -> p.getName().equals("Greg Gay")));
        assertTrue(org.getRooms().stream().anyMatch(r -> r.getID().equals("2A01")));
    }
    
    @Test
    public void testGetExistingRoom() {
        try {
            Room room = org.getRoom("2A01");
            assertEquals("2A01", room.getID());
        } catch (Exception e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testGetNonExistingRoom() {
        Exception exception = assertThrows(Exception.class, 
            () -> org.getRoom("NonExistentRoom"));
        assertEquals("Requested room does not exist", exception.getMessage());
    }
    
    @Test
    public void testGetExistingEmployee() {
        try {
            Person employee = org.getEmployee("Greg Gay");
            assertEquals("Greg Gay", employee.getName());
        } catch (Exception e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testGetNonExistingEmployee() {
        Exception exception = assertThrows(Exception.class, 
            () -> org.getEmployee("NonExistent Person"));
        assertEquals("Requested employee does not exist", exception.getMessage());
    }
}