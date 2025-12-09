package Marketing;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class MarketingManager {
    private MarketingSystem marketingSystem;
    private List<Command> commands;
    private Scanner sc;

    public MarketingManager(MarketingSystem marketingSystem) {
        this.marketingSystem = marketingSystem;
        this.commands = new ArrayList<>();
    }

    public void addCommand(Command command) {
        commands.add(command);
    }

    public void displayMenu(Scanner sc) {
        this.sc = sc;
        initializeCommands();

        boolean running = true;
        while (running) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("         MARKETING DEPARTMENT MENU");
            System.out.println("=".repeat(60));

            // Dynamically display the commands
            for (int i = 0; i < commands.size(); i++) {
                System.out.println((i + 1) + ". " + commands.get(i).displayDescription());
            }

            System.out.println((commands.size() + 1) + ". Return to main menu");
            System.out.println("=".repeat(60));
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

            if (choice >= 1 && choice <= commands.size()) {
                commands.get(choice - 1).execute();
            } else if (choice == commands.size() + 1) {
                running = false;
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    private void initializeCommands() {
        commands.clear(); // Clear in case menu is called multiple times
        commands.add(new CreateCampaignCommand(marketingSystem, sc));
        commands.add(new ListCampaignsCommand(marketingSystem, sc));
        commands.add(new EditCampaignCommand(marketingSystem, sc));
        commands.add(new RemoveCampaignCommand(marketingSystem, sc));
        commands.add(new SearchCampaignCommand(marketingSystem, sc));
        commands.add(new SortCampaignCommand(marketingSystem, sc));
        // Add more commands here
    }
}
