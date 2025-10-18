package edu.sc.csce747.MeetingPlanner;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

public class CalendarTest {
    
    private Calendar calendar;
    
    @BeforeEach
    public void setUp() {
        calendar = new Calendar();
    }
    
    @Test
    public void testAddMeeting_holiday() {
        // Create Midsommar holiday
        try {
            Meeting midsommar = new Meeting(6, 26, "Midsommar");
            calendar.addMeeting(midsommar);
            // Verify that it was added.
            Boolean added = calendar.isBusy(6, 26, 0, 23);
            assertTrue(added, "Midsommar should be marked as busy on the calendar");
        } catch(TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testAddMeeting_validMeeting() {
        try {
            Meeting meeting = new Meeting(3, 15, 10, 12);
            calendar.addMeeting(meeting);
            assertTrue(calendar.isBusy(3, 15, 10, 12));
        } catch(TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testAddMeeting_overlappingMeeting() {
        try {
            Meeting meeting1 = new Meeting(3, 15, 10, 12);
            Meeting meeting2 = new Meeting(3, 15, 11, 13);
            calendar.addMeeting(meeting1);
            
            TimeConflictException exception = assertThrows(TimeConflictException.class, 
                () -> calendar.addMeeting(meeting2));
            assertTrue(exception.getMessage().contains("Overlap with another item"));
        } catch(TimeConflictException e) {
            fail("First meeting should be added without exception");
        }
    }
    
    @Test
    public void testAddMeeting_invalidDate() {
        Meeting invalidMeeting = new Meeting(2, 30, 10, 12);
        
        TimeConflictException exception = assertThrows(TimeConflictException.class, 
            () -> calendar.addMeeting(invalidMeeting));
        assertEquals("Day does not exist.", exception.getMessage());
    }
    
    @Test
    public void testAddMeeting_invalidMonth() {
        Meeting invalidMeeting = new Meeting(13, 15, 10, 12);
        
        TimeConflictException exception = assertThrows(TimeConflictException.class, 
            () -> calendar.addMeeting(invalidMeeting));
        assertEquals("Month does not exist.", exception.getMessage());
    }
    
    @Test
    public void testAddMeeting_invalidTime() {
        Meeting invalidMeeting = new Meeting(3, 15, 25, 26);
        
        TimeConflictException exception = assertThrows(TimeConflictException.class, 
            () -> calendar.addMeeting(invalidMeeting));
        assertEquals("Illegal hour.", exception.getMessage());
    }
    
    @Test
    public void testAddMeeting_startAfterEnd() {
        Meeting invalidMeeting = new Meeting(3, 15, 14, 10);
        
        TimeConflictException exception = assertThrows(TimeConflictException.class, 
            () -> calendar.addMeeting(invalidMeeting));
        assertEquals("Meeting starts before it ends.", exception.getMessage());
    }
    
    @Test
    public void testIsBusy_freeTime() {
        try {
            assertFalse(calendar.isBusy(3, 15, 10, 12));
        } catch(TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testIsBusy_partialOverlap() {
        try {
            Meeting meeting = new Meeting(3, 15, 10, 12);
            calendar.addMeeting(meeting);
            
            assertTrue(calendar.isBusy(3, 15, 9, 11)); // Overlap at start
            assertTrue(calendar.isBusy(3, 15, 11, 13)); // Overlap at end
            assertTrue(calendar.isBusy(3, 15, 9, 13)); // Complete overlap
        } catch(TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testClearSchedule() {
        try {
            Meeting meeting = new Meeting(3, 15, 10, 12);
            calendar.addMeeting(meeting);
            assertTrue(calendar.isBusy(3, 15, 10, 12));
            
            calendar.clearSchedule(3, 15);
            assertFalse(calendar.isBusy(3, 15, 10, 12));
        } catch(TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testPrintAgenda() {
        try {
            Meeting meeting1 = new Meeting(3, 15, 10, 12);
            Meeting meeting2 = new Meeting(3, 16, 14, 16);
            calendar.addMeeting(meeting1);
            calendar.addMeeting(meeting2);
            
            String monthAgenda = calendar.printAgenda(3);
            assertTrue(monthAgenda.contains("3/15"));
            assertTrue(monthAgenda.contains("3/16"));
            
            String dayAgenda = calendar.printAgenda(3, 15);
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
            calendar.addMeeting(meeting);
            
            Meeting retrieved = calendar.getMeeting(3, 15, 0);
            assertEquals(3, retrieved.getMonth());
            assertEquals(15, retrieved.getDay());
            
            calendar.removeMeeting(3, 15, 0);
            assertFalse(calendar.isBusy(3, 15, 10, 12));
        } catch(TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testNonExistentDays() {
        try {
            // February 29th should be marked as busy (non-existent day)
            assertTrue(calendar.isBusy(2, 29, 0, 23));
            assertTrue(calendar.isBusy(2, 30, 0, 23));
            assertTrue(calendar.isBusy(2, 31, 0, 23));
            
            // April 31st should be marked as busy (non-existent day)
            assertTrue(calendar.isBusy(4, 31, 0, 23));
        } catch(TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
}