package Marketing;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class SortCampaignCommand implements Command {
    private MarketingSystem marketingSystem;
    private Scanner sc;

    public SortCampaignCommand(MarketingSystem marketingSystem, Scanner sc) {
        this.marketingSystem = marketingSystem;
        this.sc = sc;
    }

    @Override
    public String displayDescription() {
        return "Sort Campaigns";
    }

    @Override
    public void execute() {
        marketingSystem.syncCampaignsWithFile("campaigns.txt");

        List<Campaign> campaigns = marketingSystem.getCampaigns();
        if (marketingSystem.getCampaigns().isEmpty()) {
            System.out.println("No campaigns to sort.");
            return;
        }

        System.out.println("Sort by:");
        System.out.println("1. Name");
        System.out.println("2. Budget");
        System.out.println("3. Start Date");
        System.out.print("Enter choice: ");
        String choice = sc.nextLine().trim();

        System.out.println("Order:");
        System.out.println("1. Ascending");
        System.out.println("2. Descending");
        System.out.print("Enter choice: ");
        String orderChoice = sc.nextLine().trim();
        boolean ascending = !"2".equals(orderChoice);

        Comparator<Campaign> comparator;

        switch (choice) {
            case "1":
                comparator = Comparator.comparing(
                        c -> c.getName().toLowerCase());
                break;
            case "2":
                comparator = Comparator.comparingDouble(Campaign::getBudget);
                break;
            case "3":
                comparator = new SortByStartDate();
                break;
            default:
                System.out.println("Invalid sort choice. Showing unsorted list.");
                comparator = null;
        }

        if (comparator != null) {
            if (!ascending) {
                comparator = comparator.reversed();
            }
            Collections.sort(campaigns, comparator);
        }

        System.out.println("\nSorted Campaigns:");
        for (Campaign c : campaigns) {
            System.out.println(c);
            System.out.println("=".repeat(60) + "\n");
        }
    }

    class SortByStartDate implements Comparator<Campaign> {
        @Override
        public int compare(Campaign a, Campaign b) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M/d/yyyy");
            LocalDate dateA = LocalDate.parse(a.getStartDate(), formatter);
            LocalDate dateB = LocalDate.parse(b.getStartDate(), formatter);
            return dateA.compareTo(dateB);
        }
    }
}
