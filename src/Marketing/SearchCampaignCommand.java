package Marketing;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SearchCampaignCommand implements Command {
    private MarketingSystem marketingSystem;
    private Scanner sc;

    public SearchCampaignCommand(MarketingSystem marketingSystem, Scanner sc) {
        this.marketingSystem = marketingSystem;
        this.sc = sc;
    }

    @Override
    public String displayDescription() {
        return "Search Campaign";
    }

    @Override
    public void execute() {
        while (true) {
            search();

            System.out.println("Search again? (y/n): ");
            String again = sc.nextLine();
            if (!"y".equalsIgnoreCase(again)) {
                break;
            }
        }
    }

    public void search() {
        marketingSystem.syncCampaignsWithFile("campaigns.txt");
        System.out.println("Enter keyword to search campaign name: ");
        String keyword = sc.nextLine().toLowerCase();
        List<Campaign> list = marketingSystem.getCampaigns();
        // System.out.println(list);
        List<Campaign> results = new ArrayList<>();
        for (Campaign c : marketingSystem.getCampaigns()) {
            if (c.getName().toLowerCase().contains(keyword)) {
                results.add(c);
            }
        }

        if (results.isEmpty()) {
            System.out.println("No campaigns found matching: " + keyword);
        }

        System.out.println("Matching campaigns:");
        for (Campaign c : results) {
            System.out.println(c);
        }

    }
}
