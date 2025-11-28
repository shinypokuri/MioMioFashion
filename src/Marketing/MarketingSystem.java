package Marketing;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class MarketingSystem {
    private ArrayList<Campaign> campaigns = new ArrayList<>();
    private int campaignCounter = 1;

    public void addCampaign(Campaign campaign) {
        campaigns.add(campaign);
    }

    public ArrayList<Campaign> getCampaigns() {
        return campaigns;
    }

    public String generateCampaignID() {
        // Sync with file to ensure we have all existing campaigns
        syncCampaignsWithFile("campaigns.txt");

        int maxID = 0;
        for (Campaign c : campaigns) {
            if (c.getId() != null && c.getId().startsWith("CAM")) {
                try {
                    int num = Integer.parseInt(c.getId().substring(3));
                    if (num > maxID) {
                        maxID = num;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error parsing campaign ID: " + e.getMessage());
                }
            }
        }
        campaignCounter = Math.max(campaignCounter, maxID + 1);
        return String.format("CAM%03d", campaignCounter++);
    }

    public void saveToFile(String filename) {
        try (FileWriter writer = new FileWriter(filename, true)) {
            for (Campaign c : campaigns) {
                String line = c.getId() + "," + c.getName() + "," + c.getType() + "," + c.getStartDate() + "," +
                        c.getEndDate() + "," + c.getBudget() + "," + c.getTargetAudience() + "," + c.getVenue() + "\n";
                writer.write(line);
            }
        } catch (IOException e) {
            System.out.println("Error saving campaigns: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 8) {
                    String id = parts[0];
                    String name = parts[1];
                    String type = parts[2].trim();
                    String startDate = parts[3].trim();
                    String endDate = parts[4].trim();
                    double budget = Double.parseDouble(parts[5].trim());
                    String targetAudience = parts[6];
                    String venue = parts[7];
                    Campaign campaign = new Campaign(id, name, type, startDate, endDate, budget, targetAudience, venue);
                    campaigns.add(campaign);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading campaigns: " + e.getMessage());
        }
    }

    public void syncCampaignsWithFile(String filename) {
        campaigns.clear();
        loadFromFile(filename);
    }

    public void listCampaigns() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    CAMPAIGNS LIST");
        System.out.println("=".repeat(60));
        if (campaigns.isEmpty()) {
            System.out.println("No campaigns found.");
            System.out.println("=".repeat(60) + "\n");

            return;
        }
        for (int i = 0; i < campaigns.size(); i++) {
            System.out.println("-".repeat(60));
            System.out.println("Campaign #" + (i + 1));
            System.out.println(campaigns.get(i));
        }
        System.out.println("=".repeat(60) + "\n");
    }

    public Campaign findCampaignById(String id) {
        syncCampaignsWithFile("campaigns.txt");
        for (Campaign c : campaigns) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    public boolean updateCampaign(String id, Campaign updatedCampaign) {
        syncCampaignsWithFile("campaigns.txt");
        for (int i = 0; i < campaigns.size(); i++) {
            if (campaigns.get(i).getId().equals(id)) {
                campaigns.set(i, updatedCampaign);
                overwriteFile("campaigns.txt");
                return true;
            }
        }
        return false;
    }

    private void overwriteFile(String filename) {
        try (FileWriter writer = new FileWriter(filename, false)) {
            for (Campaign c : campaigns) {
                String line = c.getId() + "," + c.getName() + "," + c.getType() + "," +
                        c.getStartDate() + ", " + c.getEndDate() + "," +
                        c.getBudget() + "," + c.getTargetAudience() + "," +
                        c.getVenue() + "\n";
                writer.write(line);
            }
        } catch (IOException e) {
            System.out.println("Error saving campaigns: " + e.getMessage());
        }
    }

    public boolean removeCampaign(String id) {
        syncCampaignsWithFile("campaigns.txt");
        for (int i = 0; i < campaigns.size(); i++) {
            if (campaigns.get(i).getId().equals(id)) {
                Campaign removed = campaigns.remove(i);
                overwriteFile("campaigns.txt");
                return true;
            }
        }
        return false;
    }
}
