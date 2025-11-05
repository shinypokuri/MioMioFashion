package Marketing;
import java.util.Scanner;

public class MarketingManager implements Manager {
    private MarketingSystem marketingSystem;

    public MarketingManager(MarketingSystem marketingSystem) {
        this.marketingSystem = marketingSystem;
    }

    @Override
    public void displayMenu(Scanner sc) {
        boolean running = true;
        while (running) {
            System.out.println("Marketing Department Menu:");
            System.out.println("1. Create new campaign");
            System.out.println("2. List all campaigns");
            System.out.println("3. Return to main menu");
            System.out.print("Enter your choice: ");

            int choice = -1;
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine(); // consume the newline
            } else {
                System.out.println("Invalid input. Please enter a number.");
                sc.nextLine(); // clear input
                continue;
            }

            switch (choice) {
                case 1:
                    createCampaign(sc);
                    break;
                case 2:
                    marketingSystem.syncCampaignsWithFile("campaigns.txt");
                    marketingSystem.listCampaigns();
                    break;
                case 3:
                    running = false; // return to main menu
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    public void createCampaign(Scanner sc) {

        System.out.print("Enter campaign name: ");
        String name = sc.nextLine();

        System.out.print("Enter campaign type: ");
        String type = sc.nextLine();

        System.out.print("Enter start date: ");
        String startDate = sc.nextLine();

        System.out.print("Enter end date: ");
        String endDate = sc.nextLine();

        System.out.print("Enter budget: ");
        double budget = sc.nextDouble();
        sc.nextLine(); // consume newline

        System.out.print("Enter target audience: ");
        String targetAudience = sc.nextLine();

        Campaign campaign = new Campaign(name, type, startDate, endDate, budget, targetAudience);
        marketingSystem.addCampaign(campaign);
        marketingSystem.saveToFile("campaigns.txt");

        System.out.println("Campaign created!\n" + campaign);

        // sc.close();
    }
}
