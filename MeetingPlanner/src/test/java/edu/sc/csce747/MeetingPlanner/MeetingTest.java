package edu.sc.csce747.MeetingPlanner;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

public class MeetingTest {
    
    private Meeting meeting;
    private ArrayList<Person> attendees;
    private Room room;
    
    @BeforeEach
    public void setUp() {
        attendees = new ArrayList<>();
        attendees.add(new Person("John Doe"));
        attendees.add(new Person("Jane Smith"));
        room = new Room("2A01");
        meeting = new Meeting(3, 15, 10, 12, attendees, room, "Team Meeting");
    }
    
    @Test
    public void testMeetingConstructor() {
        assertEquals(3, meeting.getMonth());
        assertEquals(15, meeting.getDay());
        assertEquals(10, meeting.getStartTime());
        assertEquals(12, meeting.getEndTime());
        assertEquals("Team Meeting", meeting.getDescription());
        assertEquals(room, meeting.getRoom());
        assertEquals(2, meeting.getAttendees().size());
    }
    
    @Test
    public void testMeetingConstructorSimple() {
        Meeting simpleMeeting = new Meeting(3, 15);
        assertEquals(3, simpleMeeting.getMonth());
        assertEquals(15, simpleMeeting.getDay());
        assertEquals(0, simpleMeeting.getStartTime());
        assertEquals(23, simpleMeeting.getEndTime());
    }
    
    @Test
    public void testMeetingConstructorWithDescription() {
        Meeting descMeeting = new Meeting(3, 15, "Holiday");
        assertEquals(3, descMeeting.getMonth());
        assertEquals(15, descMeeting.getDay());
        assertEquals("Holiday", descMeeting.getDescription());
    }
    
    @Test
    public void testAddAndRemoveAttendee() {
        Person newPerson = new Person("Bob Wilson");
        meeting.addAttendee(newPerson);
        assertEquals(3, meeting.getAttendees().size());
        
        meeting.removeAttendee(newPerson);
        assertEquals(2, meeting.getAttendees().size());
    }
    
    @Test
    public void testSetters() {
        meeting.setMonth(4);
        meeting.setDay(20);
        meeting.setStartTime(14);
        meeting.setEndTime(16);
        meeting.setDescription("Updated Meeting");
        
        assertEquals(4, meeting.getMonth());
        assertEquals(20, meeting.getDay());
        assertEquals(14, meeting.getStartTime());
        assertEquals(16, meeting.getEndTime());
        assertEquals("Updated Meeting", meeting.getDescription());
    }
    
    @Test
    public void testToString() {
        String result = meeting.toString();
        assertTrue(result.contains("3/15"));
        assertTrue(result.contains("10 - 12"));
        assertTrue(result.contains("2A01"));
        assertTrue(result.contains("Team Meeting"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("Jane Smith"));
    }
    
    @Test
    public void testDefaultConstructor() {
        Meeting defaultMeeting = new Meeting();
        assertEquals(0, defaultMeeting.getMonth());
        assertEquals(0, defaultMeeting.getDay());
        assertEquals(0, defaultMeeting.getStartTime());
        assertEquals(0, defaultMeeting.getEndTime());
    }
}