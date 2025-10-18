package edu.sc.csce747.MeetingPlanner;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RoomTest {
    
    private Room room;
    
    @BeforeEach
    public void setUp() {
        room = new Room("2A01");
    }
    
    @Test
    public void testRoomConstructor() {
        assertEquals("2A01", room.getID());
    }
    
    @Test
    public void testDefaultConstructor() {
        Room defaultRoom = new Room();
        assertEquals("", defaultRoom.getID());
    }
    
    @Test
    public void testAddMeeting() {
        try {
            Meeting meeting = new Meeting(3, 15, 10, 12);
            room.addMeeting(meeting);
            
            assertTrue(room.isBusy(3, 15, 10, 12));
        } catch(TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testAddMeetingConflict() {
        try {
            Meeting meeting1 = new Meeting(3, 15, 10, 12);
            Meeting meeting2 = new Meeting(3, 15, 11, 13);
            room.addMeeting(meeting1);
            
            TimeConflictException exception = assertThrows(TimeConflictException.class, 
                () -> room.addMeeting(meeting2));
            assertTrue(exception.getMessage().contains("Conflict for room 2A01"));
        } catch(TimeConflictException e) {
            fail("First meeting should be added without exception");
        }
    }
    
    @Test
    public void testPrintAgenda() {
        try {
            Meeting meeting = new Meeting(3, 15, 10, 12);
            room.addMeeting(meeting);
            
            String monthAgenda = room.printAgenda(3);
            assertTrue(monthAgenda.contains("3/15"));
            
            String dayAgenda = room.printAgenda(3, 15);
            assertTrue(dayAgenda.contains("3/15"));
            assertTrue(dayAgenda.contains("10 - 12"));
        } catch(TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }
    
}