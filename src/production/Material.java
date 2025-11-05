package production;

public class Material {
    private String name;
    private int quantity;

    public Material(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void reduceQuantity(int amount) {
        this.quantity = Math.max(0, quantity - amount);
    }

    public void restock(int amount) {
        this.quantity += amount;
    }
}
