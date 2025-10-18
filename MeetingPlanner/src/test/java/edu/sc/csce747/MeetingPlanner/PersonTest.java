package edu.sc.csce747.MeetingPlanner;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PersonTest {
    
    private Person person;
    
    @BeforeEach
    public void setUp() {
        person = new Person("John Doe");
    }
    
    @Test
    public void testPersonConstructor() {
        assertEquals("John Doe", person.getName());
    }
    
    @Test
    public void testDefaultConstructor() {
        Person defaultPerson = new Person();
        assertEquals("", defaultPerson.getName());
    }
    
    @Test
    public void testAddMeeting() {
        try {
            Meeting meeting = new Meeting(3, 15, 10, 12);
            person.addMeeting(meeting);
            
            assertTrue(person.isBusy(3, 15, 10, 12));
        } catch(TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testAddMeetingConflict() {
        try {
            Meeting meeting1 = new Meeting(3, 15, 10, 12);
            Meeting meeting2 = new Meeting(3, 15, 11, 13);
            person.addMeeting(meeting1);
            
            TimeConflictException exception = assertThrows(TimeConflictException.class, 
                () -> person.addMeeting(meeting2));
            assertTrue(exception.getMessage().contains("Conflict for attendee John Doe"));
        } catch(TimeConflictException e) {
            fail("First meeting should be added without exception");
        }
    }
    
    @Test
    public void testPrintAgenda() {
        try {
            Meeting meeting = new Meeting(3, 15, 10, 12);
            person.addMeeting(meeting);
            
            String monthAgenda = person.printAgenda(3);
            assertTrue(monthAgenda.contains("3/15"));
            
            String dayAgenda = person.printAgenda(3, 15);
            assertTrue(dayAgenda.contains("3/15"));
            assertTrue(dayAgenda.contains("10 - 12"));
        } catch(TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testGetAndRemoveMeeting() {
        try {
            Meeting meeting = new Meeting(3, 15, 10, 12);
            person.addMeeting(meeting);
            
            Meeting retrieved = person.getMeeting(3, 15, 0);
            assertEquals(3, retrieved.getMonth());
            assertEquals(15, retrieved.getDay());
            
            person.removeMeeting(3, 15, 0);
            assertFalse(person.isBusy(3, 15, 10, 12));
        } catch(TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
}