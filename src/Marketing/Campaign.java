package Marketing;

public class Campaign {
    private String id;
    private String name;
    private String type;
    private String startDate;
    private String endDate;
    private double budget;
    private String targetAudience;
    private String venue;

    public Campaign(String id, String name, String type, String startDate, String endDate, double budget,
            String targetAudience, String venue) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
        this.targetAudience = targetAudience;
        this.venue = venue;
    }

    public String getId() {
        return id;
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

    public String getVenue() {
        return venue;
    }

    public String toString() {
        return "  ID: " + id + "\n" +
                "  Name: " + name + "\n" +
                "  Type: " + type + "\n" +
                "  Dates: " + startDate + " to " + endDate + "\n" +
                "  Budget: $" + String.format("%.2f", budget) + "\n" +
                "  Target Audience: " + targetAudience + "\n" +
                "  Venue: " + venue;
    }

}