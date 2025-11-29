package Security;

/*
@author
Maisha Rahman Chowdhury
*/

import Security.IVisitorSystem;
import Security.Visitor;
import java.io.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class VisitorSystem implements IVisitorSystem {
    private List<Visitor> visitors;

    public VisitorSystem() {
        visitors = new ArrayList<>();
        loadVisitorsFromFile();
    }
    public boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");
    }
    @Override
    public Visitor getVisitorByEmail(String email) {
        for (Visitor v : visitors) {
            if (v.getEmail().equalsIgnoreCase(email)) {
                return v;
            }
        }
        return null;
    }



    @Override
    public void registerVisitor(String name, String email, String reason, String expectedFor) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Do you want to continue registration? (yes/no): ");
        String confirm = sc.nextLine().trim().toLowerCase();

        if (confirm.equals("no") || confirm.equals("n")) {
            System.out.println("Registration cancelled. No data was saved.");
            return;
        }

        if (!isValidEmail(email)) {
            System.out.println("Invalid email format. Please try again.");
            return;
        }

        Visitor flagged = null;
        for (Visitor v : visitors) {
            if (v.getEmail().equalsIgnoreCase(email)) {
                if (v.getStatus() != null && v.getStatus().toUpperCase().startsWith("FLAGGED")) {
                    flagged = v;
                    break;
                }
            }
        }

        if (flagged != null) {
            System.out.println("Entry denied. Visitor is flagged and requires supervisor review.");

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("visitor_audit.txt", true))) {
                bw.write("DENIED ENTRY: " + email + " | Reason: Flagged status | Timestamp: " + java.time.LocalDateTime.now());
                bw.newLine();
            } catch (IOException e) {
                System.out.println("Error accessing visitor records. Please try again or contact admin.");
            }

            return; // STOP registration
        }

        for (Visitor v : visitors) {
            if (v.isActive() && v.getEmail().equalsIgnoreCase(email)) {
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
                    if (parts.length >= 8) {
                        v.setStatus(parts[7]);
                    } else {
                        v.setStatus("ACTIVE");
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

        Scanner sc = new Scanner(System.in);
        System.out.print("Confirm checkout? (yes/no): ");
        if (sc.nextLine().trim().equalsIgnoreCase("no")) {
            System.out.println("Checkout cancelled.");
            return;
        }

        boolean found = false;

        if (!isValidEmail(email)) {
            System.out.println("Invalid email format. Please try again.");
            return;
        }

        for (Visitor v : visitors) {
            if (v.getEmail().equalsIgnoreCase(email)) {
                found = true;

                if (v.isActive()) {
                    v.setTimeOutToNow();

                    try {
                        updateVisitorFile();
                        System.out.println("Visitor successfully checked out: " + v.getEmail());
                    } catch (Exception e) {
                        System.out.println("Error updating visitor file. Attempting recovery...");
                        createBackupFile();
                    }
                    return;

                } else {
                    System.out.println("Visitor was already checked out: " + v.getEmail());
                    return;
                }
            }
        }

        if (!found) {
            System.out.println("No active visitor found with this email.");
        }
    }
    private void createBackupFile() {
        try {
            File original = new File("visitors.txt");
            File backup = new File("visitors_backup.txt");

            try (FileInputStream in = new FileInputStream(original);
                 FileOutputStream out = new FileOutputStream(backup)) {
                byte[] buffer = new byte[1024];
                int length;
                while ((length = in.read(buffer)) > 0) {
                    out.write(buffer, 0, length);
                }
            }

            System.out.println("Backup created successfully: visitors_backup.txt");
        } catch (IOException e) {
            System.out.println("Backup failed: " + e.getMessage());
        }
    }
    private void updateVisitorFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("visitors.txt", false))) {
            for (Visitor v : visitors) {
                String timeIn = (v.getTimeIn() != null) ? v.getTimeIn() : "null";
                String timeOut = (v.getTimeOut() != null)
                        ? v.getTimeOut().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
                        : "null";

                writer.write(String.join(",",
                        v.getVisitorID(),
                        v.getName(),
                        v.getEmail(),
                        v.getReason(),
                        v.getExpectedFor(),
                        timeIn,
                        timeOut,
                        v.getStatus()
                ));
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing visitors file: " + e.getMessage());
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
    @Override
    public void flagVisitor(String email, String reason) {
        boolean found = false;
        if (!isValidEmail(email)) {
            System.out.println("Invalid email format. Please try again.");
            return;
        }
        for (Visitor v : visitors) {
            if (v.isActive() && v.getEmail().equalsIgnoreCase(email)) {
                found = true;
                if (v.getStatus().startsWith("FLAGGED")) {
                    System.out.println("Visitor already flagged: " + v.getName());
                    return;
                }
                v.setStatus("FLAGGED: " + reason);
                System.out.println("Visitor flagged for review: " + v.getEmail() + " (" + reason + ")");
                updateVisitorFile();
                break;
            }
        }

        if (!found) {
            System.out.println("No active visitor found with this email.");
        }
    }
    @Override
    public void cancelFlag(String email) {
        Scanner scanner = new Scanner(System.in);

        if (!isValidEmail(email)) {
            System.out.println("Invalid email format. Please try again.");
            return;
        }

        for (Visitor v : visitors) {
            if (v.getEmail().equalsIgnoreCase(email)) {

                if (v.getStatus() == null || !v.getStatus().toUpperCase().startsWith("FLAGGED")) {
                    System.out.println("This visitor is not flagged. Nothing to cancel.");
                    return;
                }

                // Confirmation prompt
                System.out.print("Flagged visitor found. Confirm unflagging? (Y/N): ");
                String confirm = scanner.nextLine().trim().toUpperCase();

                if (!confirm.equals("Y")) {
                    System.out.println("Flag cancellation aborted.");
                    return;
                }

                // Update status
                v.setStatus("ACTIVE");

                try {
                    updateVisitorFile();
                    System.out.println("Flag removed. Visitor is now ACTIVE.");
                } catch (Exception e) {
                    System.out.println("Error updating visitor record. Please try again or contact admin.");
                }

                return;
            }
        }

        System.out.println("No visitor found with this email.");
    }

    public void removeVisitor(String email) {

        if (!isValidEmail(email)) {
            System.out.println("Invalid email format. Please try again.");
            return;
        }

        Visitor found = null;
        for (Visitor v : visitors) {
            if (v.getEmail().equalsIgnoreCase(email)) {
                found = v;
                break;
            }
        }

        if (found == null) {
            System.out.println("Visitor does not exist.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Confirm delete? This action is permanent. (Y/N): ");
        String confirm = scanner.nextLine().trim();

        if (!confirm.equalsIgnoreCase("Y")) {
            System.out.println("Deletion cancelled.");
            return;
        }

        try {
            visitors.remove(found);
            updateVisitorFile();
            System.out.println("Visitor record permanently removed.");
        } catch (Exception e) {
            System.out.println("Error deleting record. Recovery attempted.");
            createBackupFile();
        }
    }
    @Override
    public void updateVisitorInfo(String email, String newName, String newReason, String newExpectedFor, String newEmail) {

        if (!isValidEmail(email)) {
            System.out.println("Invalid email format. Please try again.");
            return;
        }

        Visitor target = null;
        for (Visitor v : visitors) {
            if (v.getEmail().equalsIgnoreCase(email)) {
                target = v;
                break;
            }
        }

        if (target == null) {
            System.out.println("Visitor does not exist.");
            return;
        }


        Scanner scanner = new Scanner(System.in);

        if (!newEmail.trim().isEmpty() && !isValidEmail(newEmail)) {
            System.out.println("Invalid new email. Update aborted.");
            return;
        }


        if (!newEmail.trim().isEmpty() &&
                !newEmail.equalsIgnoreCase(target.getEmail()) &&
                target.isActive()) {

            System.out.println("Warning: Email change will affect active visitor tracking. Proceed? (Y/N)");
            String warn = scanner.nextLine().trim();
            if (!warn.equalsIgnoreCase("Y")) {
                System.out.println("Update cancelled.");
                return;
            }
        }
        boolean noChanges =
                newName.trim().isEmpty() &&
                        newReason.trim().isEmpty() &&
                        newExpectedFor.trim().isEmpty() &&
                        newEmail.trim().isEmpty();

        if (noChanges) {
            System.out.println("No changes detected. Visitor information remains the same.");
            return;
        }

        System.out.print("Confirm update? (Y/N): ");
        String confirm = scanner.nextLine().trim();
        if (!confirm.equalsIgnoreCase("Y")) {
            System.out.println("Update cancelled.");
            return;
        }

        if (!newName.trim().isEmpty()) target.setName(newName);
        if (!newReason.trim().isEmpty()) target.setReason(newReason);
        if (!newExpectedFor.trim().isEmpty()) target.setExpectedFor(newExpectedFor);
        if (!newEmail.trim().isEmpty()) target.setEmail(newEmail);

        try {
            updateVisitorFile();
            System.out.println("Visitor information updated successfully.");
        } catch (Exception e) {
            System.out.println("Error updating visitor file. Recovery attempted.");
            createBackupFile();
        }
    }
}
