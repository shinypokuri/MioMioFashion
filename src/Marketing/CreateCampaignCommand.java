package Marketing;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CreateCampaignCommand implements Command {
    MarketingSystem marketingSystem;
    Scanner sc;

    public CreateCampaignCommand(MarketingSystem ms, Scanner sc) {
        this.marketingSystem = ms;
        this.sc = sc;
    }

    @Override
    public String displayDescription() {
        return "Create a new campaign";
    }

    @Override
    public void execute() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("              CREATE NEW CAMPAIGN");
        System.out.println("=".repeat(60));

        String id = marketingSystem.generateCampaignID();
        System.out.println("Campaign ID: " + id);
        System.out.println("-".repeat(60));

        System.out.print("Enter campaign name: ");
        String name = sc.nextLine();

        System.out.print("Enter campaign type: ");
        String type = sc.nextLine();

        SimpleDateFormat sdf = new SimpleDateFormat("M/d/yyyy");
        sdf.setLenient(false);
        Date now = new Date();

        Date startDateObj = null;
        String startDate;
        while (true) {
            try {
                System.out.print("Enter start date (MM/DD/YYYY): ");
                startDate = sc.nextLine();
                if (DateValidator.isValidDate(startDate, "M/d/yyyy")) {
                    startDateObj = sdf.parse(startDate);
                    if (!startDateObj.before(sdf.parse(sdf.format(now)))) {
                        break;
                    } else {
                        System.out.println("Start date must be today or after today.");
                    }
                }
            } catch (ParseException e) {
                System.out.println("Invalid start date.");
            }
        }

        Date endDateObj = null;
        String endDate;
        while (true) {
            try {
                System.out.print("Enter end date (MM/DD/YYYY): ");
                endDate = sc.nextLine();
                if (DateValidator.isValidDate(endDate, "M/d/yyyy")) {
                    endDateObj = sdf.parse(endDate);
                    if (endDateObj.equals(startDateObj) || endDateObj.after(startDateObj)) {
                        break;
                    }
                    System.out.println("End date must be after or on start date.");
                }
            } catch (ParseException e) {
                System.out.println("Invalid end date.");
            }
        }

        double budget;
        while (true) {
            try {
                System.out.print("Enter budget (number only): ");
                budget = sc.nextDouble();
                sc.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Budget must be a number.\n");
                sc.nextLine();
            }
        }

        System.out.print("Enter venue: ");
        String venue = sc.nextLine();

        System.out.print("Enter target audience: ");
        String targetAudience = sc.nextLine();

        Campaign campaign = new Campaign(id, name, type, startDate, endDate, budget, targetAudience, venue);
        marketingSystem.addCampaign(campaign);
        marketingSystem.saveToFile("campaigns.txt", campaign);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("           CAMPAIGN CREATED SUCCESSFULLY!");
        System.out.println("=".repeat(60));
        System.out.println(campaign);
        System.out.println("=".repeat(60) + "\n");
    }
}
