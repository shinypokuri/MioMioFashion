package Security;

/*
@author
Maisha Rahman Chowdhury
*/

import Security.IVisitorSystem;
import Security.Visitor;
import java.io.*;
import java.util.*;

public class VisitorSystem implements IVisitorSystem {
    private List<Visitor> visitors;

    public VisitorSystem() {
        visitors = new ArrayList<>();
        loadVisitorsFromFile();
    }

    @Override
    public void registerVisitor(String name, String email, String reason, String expectedFor) {
        for (Visitor v : visitors) {
            if (v.isActive() && v.toString().contains(email)) {
                System.out.println("Visitor already inside.");
                return;
            }
        }

        String visitorID = UUID.randomUUID().toString();
        Visitor visitor = new Visitor(visitorID, name, email, reason, expectedFor);
        visitors.add(visitor);
        saveVisitorToFile(visitor);
        System.out.println("Visitor registered successfully.");
    }

    private void loadVisitorsFromFile() {
        File file = new File("visitors.txt");
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    Visitor v = new Visitor(parts[0], parts[1], parts[2], parts[3], parts[4]);

                    v.setTimeIn(parts[5]);

                    if (parts.length >= 7 && !parts[6].equals("null") && !parts[6].isEmpty()) {
                        v.setTimeOutFromString(parts[6]);
                    }

                    visitors.add(v);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading visitors: " + e.getMessage());
        }
    }


    private void saveVisitorToFile(Visitor visitor) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("visitors.txt", true))) {
            writer.write(visitor.toFileFormat());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving visitor: " + e.getMessage());
        }
    }

    @Override
    public void displayAllVisitors() {
        if (visitors.isEmpty()) {
            System.out.println("No visitors recorded.");
            return;
        }
        for (Visitor v : visitors) {
            System.out.println(v);
        }
    }
    @Override
    public void checkOutVisitor(String email) {
        for (Visitor v : visitors) {
            if (v.isActive() && v.getEmail().equalsIgnoreCase(email)) {
                v.setTimeOutToNow();
                System.out.println("Visitor checked out successfully: " + v.getName());
                updateVisitorFile();
                return;
            }
        }
        System.out.println("No active visitor found with this email.");
    }
    private void updateVisitorFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("visitors.txt"))) {
            for (Visitor v : visitors) {
                writer.write(v.toFileFormat());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error updating visitor file: " + e.getMessage());
        }
    }

    public boolean checkActiveVisitor(String email) {
        for (Visitor v : visitors) {
            if (v.isActive() && v.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }
}
