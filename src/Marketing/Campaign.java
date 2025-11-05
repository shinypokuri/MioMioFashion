package Marketing;

public class Campaign {
    private String name;
    private String type;
    private String startDate;
    private String endDate;
    private double budget;
    private String targetAudience;

    public Campaign(String name, String type, String startDate, String endDate, double budget, String targetAudience) {
        this.name = name;
        this.type = type;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
        this.targetAudience = targetAudience;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public double getBudget() {
        return budget;
    }

    public String getTargetAudience() {
        return targetAudience;
    }

    public String toString() {
        return "Campaign: " + name + " (" + type + "), Dates: " + startDate + " to " + endDate +
                ", Budget: $" + budget + ", Target: " + targetAudience;
    }

}