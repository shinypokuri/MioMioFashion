package Security;

/*
@author
Maisha Rahman Chowdhury
*/

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Visitor {
    private String visitorID;
    private String name;
    private String email;
    private String reason;
    private String expectedFor;
    private String timeIn;
    private LocalDateTime timeOut;
    private String status; // ACTIVE, FLAGGED, INACTIVE

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Visitor(String visitorID, String name, String email, String reason, String expectedFor) {
        this.visitorID = visitorID;
        this.name = name;
        this.email = email;
        this.reason = reason;
        this.expectedFor = expectedFor;
        this.timeIn = getCurrentTime();
        this.timeOut = null;
        this.status = "ACTIVE";
    }

    private String getCurrentTime() {
        return LocalDateTime.now().format(FORMATTER);
    }

    public String getVisitorID() {
        return visitorID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getReason() {
        return reason;
    }

    public String getExpectedFor() {
        return expectedFor;
    }

    public String getTimeIn() {
        return timeIn;
    }

    public String getTimeOutAsString() {
        return (timeOut != null) ? timeOut.format(FORMATTER) : "null";
    }

    public boolean isActive() {
        return status.equalsIgnoreCase("ACTIVE") && timeOut == null;
    }

    public void setTimeIn(String timeIn) {
        this.timeIn = timeIn;
    }

    public LocalDateTime getTimeOut() {
        return timeOut;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setExpectedFor(String expectedFor) {
        this.expectedFor = expectedFor;
    }

    public void setTimeOut(LocalDateTime timeOut) {
        this.timeOut = timeOut;
    }

    public void setTimeOutToNow() {
        this.timeOut = LocalDateTime.now();
        this.status = "INACTIVE";
    }

    public void setTimeOutFromString(String timeOutStr) {
        if (timeOutStr == null || timeOutStr.equals("null") || timeOutStr.isEmpty()) {
            this.timeOut = null;
            return;
        }

        try {
            this.timeOut = LocalDateTime.parse(timeOutStr, FORMATTER);
        } catch (Exception e) {
            // fallback if timestamp format differs slightly
            this.timeOut = LocalDateTime.parse(timeOutStr.replace("T", " "));
        }
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public void setEmail(String email) { this.email = email; }



    public String toFileFormat() {
        return visitorID + "," +
                name + "," +
                email + "," +
                reason + "," +
                expectedFor + "," +
                timeIn + "," +
                getTimeOutAsString() + "," +
                status;
    }

    @Override
    public String toString() {
        return "Visitor ID: " + visitorID +
                ", Name: " + name +
                ", Email: " + email +
                ", Reason: " + reason +
                ", Expected For: " + expectedFor +
                ", Time In: " + timeIn +
                (timeOut == null ? "" : ", Time Out: " + getTimeOutAsString()) +
                ", Status: " + status;
    }
}
