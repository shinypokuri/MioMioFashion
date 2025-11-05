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

    public Visitor(String visitorID, String name, String email, String reason, String expectedFor) {
        this.visitorID = visitorID;
        this.name = name;
        this.email = email;
        this.reason = reason;
        this.expectedFor = expectedFor;
        this.timeIn = getCurrentTime();
        this.timeOut = null;
    }

    public String getVisitorID() {
        return visitorID;
    }

    public boolean isActive() {
        return timeOut == null;
    }


    private String getCurrentTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return LocalDateTime.now().format(formatter);
    }

    public String toFileFormat() {
        return visitorID + "," + name + "," + email + "," + reason + "," + expectedFor + "," + timeIn + "," + timeOut;
    }
    public String getEmail() {
        return email;
    }
    public String getName() {
        return name;
    }

    public void setTimeOutToNow() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.timeOut = LocalDateTime.now();
    }
    public void setTimeIn(String timeIn) {
        this.timeIn = timeIn;
    }

    public void setTimeOutFromString(String timeOutStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            this.timeOut = LocalDateTime.parse(timeOutStr, formatter);
        } catch (Exception e) {

            this.timeOut = LocalDateTime.parse(timeOutStr);
        }
    }



    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "Visitor ID: " + visitorID +
                ", Name: " + name +
                ", Reason: " + reason +
                ", Email: " + email +
                ", Expected For: " + expectedFor +
                ", Time In: " + timeIn +
                (timeOut == null ? "" : ", Time Out: " + timeOut.format(formatter));
    }
}
