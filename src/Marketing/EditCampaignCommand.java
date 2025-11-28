package Marketing;

import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class EditCampaignCommand implements Command {
    private MarketingSystem marketingSystem;
    private Scanner sc;

    public EditCampaignCommand(MarketingSystem marketingSystem, Scanner sc) {
        this.marketingSystem = marketingSystem;
        this.sc = sc;
    }

    @Override
    public String displayDescription() {
        return "Edit an existing campaign";
    }

    @Override
    public void execute() {
        marketingSystem.syncCampaignsWithFile("campaigns.txt");

        System.out.println("\n" + "=".repeat(60));
        System.out.println("              EDIT CAMPAIGN");
        System.out.println("=".repeat(60));
        System.out.print("Enter campaign ID to edit: ");
        String campaignId = sc.nextLine().trim();

        Campaign campaign = marketingSystem.findCampaignById(campaignId);

        if (campaign == null) {
            System.out.println("-".repeat(60));
            System.out.println("Campaign with ID " + campaignId + " not found.");
            System.out.println("=".repeat(60) + "\n");
            return;
        }

        String name = campaign.getName();
        String type = campaign.getType();
        String startDate = campaign.getStartDate();
        String endDate = campaign.getEndDate();
        double budget = campaign.getBudget();
        String targetAudience = campaign.getTargetAudience();
        String venue = campaign.getVenue();

        boolean editing = true;
        while (editing) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("        Edit Campaign: " + campaignId);
            System.out.println("=".repeat(60));
            System.out.println("Current values:");
            System.out.println("-".repeat(60));
            System.out.println("1. Name: " + name);
            System.out.println("2. Type: " + type);
            System.out.println("3. Start Date: " + startDate);
            System.out.println("4. End Date: " + endDate);
            System.out.println("5. Budget: $" + budget);
            System.out.println("6. Target Audience: " + targetAudience);
            System.out.println("7. Venue: " + venue);
            System.out.println("-".repeat(60));
            System.out.println("8. Save changes and exit");
            System.out.println("9. Cancel (discard changes)");
            System.out.println("=".repeat(60));
            System.out.print("\nSelect field to edit (1-9): ");

            int choice = -1;
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine().trim();
                    if (!newName.isEmpty()) {
                        name = newName;
                        System.out.println("Name updated to: " + name);
                    }
                    break;
                case 2:
                    System.out.print("Enter new type: ");
                    String newType = sc.nextLine().trim();
                    if (!newType.isEmpty()) {
                        type = newType;
                        System.out.println("Type updated to: " + type);
                    }
                    break;
                case 3:
                    startDate = updateStartDate(startDate);
                    break;

                case 4:
                    endDate = updateEndDate(startDate, endDate);
                    break;

                case 5:
                    budget = updateBudget(budget);
                    break;

                case 6:
                    System.out.print("Enter new target audience: ");
                    String newAudience = sc.nextLine().trim();
                    if (!newAudience.isEmpty()) {
                        targetAudience = newAudience;
                        System.out.println("Target audience updated to: " + targetAudience);
                    }
                    break;
                case 7:
                    System.out.print("Enter new venue: ");
                    String newVenue = sc.nextLine().trim();
                    if (!newVenue.isEmpty()) {
                        venue = newVenue;
                        System.out.println("Venue updated to: " + venue);
                    }
                    break;

                case 8:
                    Campaign updatedCampaign = new Campaign(campaignId, name, type, startDate, endDate, budget,
                            targetAudience, venue);
                    if (marketingSystem.updateCampaign(campaignId, updatedCampaign)) {
                        System.out.println("\n" + "=".repeat(60));
                        System.out.println("        CAMPAIGN UPDATED SUCCESSFULLY!");
                        System.out.println("=".repeat(60));
                        System.out.println(updatedCampaign);
                        System.out.println("=".repeat(60) + "\n");
                    } else {
                        System.out.println("\nError updating campaign");
                    }
                    editing = false;
                    break;

                case 9:
                    System.out.println("\nChanges discarded. Returning to menu.\n");
                    editing = false;
                    break;

                default:
                    System.out.println("Invalid option. Please select 1-9.");
            }
        }
    }

    private String updateStartDate(String currentDate) {
        SimpleDateFormat sdf = new SimpleDateFormat("M/d/yyyy");
        sdf.setLenient(false);
        Date now = new Date();

        while (true) {
            try {
                System.out.print("Enter start date (MM/DD/YYYY) [" + currentDate + "]: ");
                String startDateInput = sc.nextLine().trim();

                if (startDateInput.isEmpty()) {
                    return currentDate;
                }

                if (DateValidator.isValidDate(startDateInput, "M/d/yyyy")) {
                    Date startDateObj = sdf.parse(startDateInput);
                    if (!startDateObj.before(sdf.parse(sdf.format(now)))) {
                        System.out.println("Start date updated to: " + startDateInput);
                        return startDateInput;
                    } else {
                        System.out.println("Start date must be today or after today.");
                    }
                } else {
                    System.out.println("Invalid date format. Please use MM/DD/YYYY.");
                }
            } catch (ParseException e) {
                System.out.println("Invalid start date.");
            }
        }
    }

    private String updateEndDate(String startDate, String currentEndDate) {
        SimpleDateFormat sdf = new SimpleDateFormat("M/d/yyyy");
        sdf.setLenient(false);

        Date startDateObj = null;
        try {
            startDateObj = sdf.parse(startDate);
        } catch (ParseException e) {
            System.out.println("Error parsing start date.");
            return currentEndDate;
        }

        while (true) {
            try {
                System.out.print("Enter end date (MM/DD/YYYY) [" + currentEndDate + "]: ");
                String endDateInput = sc.nextLine().trim();

                if (endDateInput.isEmpty()) {
                    return currentEndDate;
                }

                if (DateValidator.isValidDate(endDateInput, "M/d/yyyy")) {
                    Date endDateObj = sdf.parse(endDateInput);
                    if (endDateObj.equals(startDateObj) || endDateObj.after(startDateObj)) {
                        System.out.println("End date updated to: " + endDateInput);
                        return endDateInput;
                    } else {
                        System.out.println("End date must be after or on start date (" + startDate + ").");
                    }
                } else {
                    System.out.println("Invalid date format. Please use MM/DD/YYYY.");
                }
            } catch (ParseException e) {
                System.out.println("Invalid end date.");
            }
        }
    }

    private double updateBudget(double currentBudget) {
        while (true) {
            try {
                System.out.print("Enter budget (number only) [" + currentBudget + "]: ");
                String budgetInput = sc.nextLine().trim();

                if (budgetInput.isEmpty()) {
                    return currentBudget;
                }

                double newBudget = Double.parseDouble(budgetInput);
                if (newBudget >= 0) {
                    System.out.println("Budget updated to: $" + newBudget);
                    return newBudget;
                } else {
                    System.out.println("Budget must be a positive number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Budget must be a number.");
            }
        }
    }
}
