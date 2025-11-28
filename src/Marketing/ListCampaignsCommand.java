package Marketing;

import java.util.Scanner;

public class ListCampaignsCommand implements Command {
    MarketingSystem marketingSystem;
    Scanner sc;

    public ListCampaignsCommand(MarketingSystem ms, Scanner sc) {
        this.marketingSystem = ms;
        this.sc = sc;
    }

    @Override
    public String displayDescription() {
        return "List all campaigns";
    }

    @Override
    public void execute() {
        marketingSystem.syncCampaignsWithFile("campaigns.txt");
        marketingSystem.listCampaigns();
    }
}