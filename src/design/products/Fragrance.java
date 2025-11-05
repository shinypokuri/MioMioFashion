package design.products;
import java.util.ArrayList;
import java.util.List;


public class Fragrance extends Product {
    private String scentFamily;
    private List<String> topNotes;
    private List<String> middleNotes;
    private List<String> baseNotes;
    private String concentration;
    private String bottleDesign;

   
    public Fragrance(String productID, String productName, String description, 
                     double basePrice, String collectionID, String scentFamily, 
                     String concentration, String bottleDesign) {
        super(productID, productName, "Fragrance", description, basePrice, collectionID);
        this.scentFamily = scentFamily;
        this.concentration = concentration;
        this.bottleDesign = bottleDesign;
        this.topNotes = new ArrayList<>();
        this.middleNotes = new ArrayList<>();
        this.baseNotes = new ArrayList<>();
    }


    public String getScentFamily() { return scentFamily; }
    public List<String> getTopNotes() { return topNotes; }
    public List<String> getMiddleNotes() { return middleNotes; }
    public List<String> getBaseNotes() { return baseNotes; }
    public String getConcentration() { return concentration; }
    public String getBottleDesign() { return bottleDesign; }

   
    public void setScentFamily(String scentFamily) { this.scentFamily = scentFamily; }
    public void setConcentration(String concentration) { this.concentration = concentration; }
    public void setBottleDesign(String bottleDesign) { this.bottleDesign = bottleDesign; }

    public void addTopNote(String note) {
        if (!topNotes.contains(note)) {
            topNotes.add(note);
        }
    }


    public void addMiddleNote(String note) {
        if (!middleNotes.contains(note)) {
            middleNotes.add(note);
        }
    }

    public void addBaseNote(String note) {
        if (!baseNotes.contains(note)) {
            baseNotes.add(note);
        }
    }

    @Override
    public boolean validate() {
        return productID != null && !productID.isEmpty() &&
               productName != null && !productName.isEmpty() &&
               scentFamily != null && !scentFamily.isEmpty() &&
               concentration != null && !concentration.isEmpty() &&
               !topNotes.isEmpty() && !middleNotes.isEmpty() && !baseNotes.isEmpty() &&
               basePrice > 0;
    }

    @Override
    public String toFileString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PRODUCT_START\n");
        sb.append("ProductID:").append(productID).append("\n");
        sb.append("ProductType:Fragrance\n");
        sb.append("ProductName:").append(productName).append("\n");
        sb.append("Description:").append(description).append("\n");
        sb.append("BasePrice:").append(basePrice).append("\n");
        sb.append("CollectionID:").append(collectionID).append("\n");
        sb.append("ScentFamily:").append(scentFamily).append("\n");
        sb.append("TopNotes:").append(String.join(",", topNotes)).append("\n");
        sb.append("MiddleNotes:").append(String.join(",", middleNotes)).append("\n");
        sb.append("BaseNotes:").append(String.join(",", baseNotes)).append("\n");
        sb.append("Concentration:").append(concentration).append("\n");
        sb.append("BottleDesign:").append(bottleDesign).append("\n");
        sb.append("MaterialIDs:").append(String.join(",", materials)).append("\n");
        sb.append("PRODUCT_END\n");
        return sb.toString();
    }
}