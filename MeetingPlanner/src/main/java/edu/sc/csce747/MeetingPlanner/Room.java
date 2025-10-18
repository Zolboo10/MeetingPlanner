package edu.sc.csce747.MeetingPlanner;

import java.util.ArrayList;

public class Room {
    private String ID;
    private Calendar calendar;

    public Room() {
        this.ID = "Unknown";
        this.calendar = new Calendar();
    }

    public Room(String ID) {
        this.ID = ID;
        this.calendar = new Calendar();
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public boolean isBusy(int month, int day, int start, int end) throws TimeConflictException {
        return calendar.isBusy(month, day, start, end);
    }

    public void addMeeting(Meeting meeting) throws TimeConflictException {
        try {
            calendar.addMeeting(meeting);
        } catch (TimeConflictException e) {
            throw new TimeConflictException("Conflict for room " + ID + ": " + e.getMessage());
        }
    }

    public String printAgenda(int month) {
        return calendar.printAgenda(month);
    }

    public String printAgenda(int month, int day) {
        return calendar.printAgenda(month, day);
    }
}
