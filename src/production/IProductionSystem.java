package production;

public interface IProductionSystem {
    void requestBatchCreation(String designID);
    boolean validateDesign(String designID);
    void queueBatchForLater(String designID);

    void updateBatchProgress(String batchID);
    void inspectBatch(String batchID);
}
