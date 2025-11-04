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
    private String timeOut;

    public Visitor(String visitorID, String name, String email, String reason, String expectedFor) {
        this.visitorID = visitorID;
        this.name = name;
        this.email = email;
        this.reason = reason;
        this.expectedFor = expectedFor;
        this.timeIn = getCurrentTime();
        this.timeOut = "";
    }

    public String getVisitorID() {
        return visitorID;
    }

    public boolean isActive() {
        return timeOut == null || timeOut.isEmpty();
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
        this.timeOut = LocalDateTime.now().format(formatter);
    }


    @Override
    public String toString() {
        return "Visitor ID: " + visitorID +
                ", Name: " + name +
                ", Reason: " + reason +
                ", Email: " + email +
                ", Expected For: " + expectedFor +
                ", Time In: " + timeIn +
                (timeOut.isEmpty() ? "" : ", Time Out: " + timeOut);
    }
}
