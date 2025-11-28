package Marketing;

import java.util.Scanner;

public class RemoveCampaignCommand implements Command {
    private MarketingSystem marketingSystem;
    private Scanner sc;

    public RemoveCampaignCommand(MarketingSystem marketingSystem, Scanner sc) {
        this.marketingSystem = marketingSystem;
        this.sc = sc;
    }

    @Override
    public String displayDescription() {
        return "Remove a campaign";
    }

    @Override
    public void execute() {
        marketingSystem.syncCampaignsWithFile("campaigns.txt");

        // Show available campaigns first
        System.out.println("\nAvailable campaigns:");
        marketingSystem.listCampaigns();

        System.out.print("\nEnter campaign ID to remove: ");
        String campaignId = sc.nextLine().trim();

        // Find and show the campaign before deletion
        Campaign campaign = marketingSystem.findCampaignById(campaignId);

        if (campaign == null) {
            System.out.println("Campaign with ID " + campaignId + " not found.");
            return;
        }

        // Confirm deletion
        System.out.println("\nCampaign to be removed:");
        System.out.println(campaign);
        System.out.print("Are you sure you want to remove this campaign? (y/n): ");
        String confirmation = sc.nextLine().trim().toLowerCase();

        if (confirmation.equals("yes") || confirmation.equals("y")) {
            if (marketingSystem.removeCampaign(campaignId)) {
                System.out.println("Campaign " + campaignId + " has been removed successfully.");
            } else {
                System.out.println("Error removing campaign.");
            }
        } else {
            System.out.println("Removal cancelled.");
        }
    }
}
