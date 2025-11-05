package Marketing;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class MarketingSystem {
    private ArrayList<Campaign> campaigns = new ArrayList<>();

    public void addCampaign(Campaign campaign) {
        campaigns.add(campaign);
    }

    public ArrayList<Campaign> getCampaigns() {
        return campaigns;
    }

    public void saveToFile(String filename) {
        try (FileWriter writer = new FileWriter(filename, true)) {
            for (Campaign c : campaigns) {
                String line = c.getName() + "," + c.getType() + "," + c.getStartDate() + "," +
                        c.getEndDate() + "," + c.getBudget() + "," + c.getTargetAudience() + "\n";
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
                if (parts.length == 6) {
                    String name = parts[0];
                    String type = parts[1];
                    String startDate = parts[2];
                    String endDate = parts[3];
                    double budget = Double.parseDouble(parts[4]);
                    String targetAudience = parts[5];
                    Campaign campaign = new Campaign(name, type, startDate, endDate, budget, targetAudience);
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
        for (Campaign c : campaigns) {
            System.out.println(c);
        }
    }
}
