package production;

public interface IProductionSystem {
    void requestBatchCreation(String designID);
    boolean validateDesign(String designID);
    void queueBatchForLater(String designID);
}
