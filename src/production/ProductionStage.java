package production;

public enum ProductionStage {
    NOT_STARTED,
    CUTTING,
    STITCHING,
    ASSEMBLY,
    FINISHING,
    PACKAGING,
    COMPLETED;

    public static void printStages() {
        System.out.println("\nAvailable Stages:");
        int i = 1;
        for (ProductionStage stage : ProductionStage.values()) {
            System.out.println(i + ". " + stage);
            i++;
        }
    }

    public static ProductionStage fromNumber(int num) {
        if (num < 1 || num > ProductionStage.values().length) return null;
        return ProductionStage.values()[num - 1];
    }

    public static ProductionStage fromName(String name) {
        try {
            return ProductionStage.valueOf(name.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
