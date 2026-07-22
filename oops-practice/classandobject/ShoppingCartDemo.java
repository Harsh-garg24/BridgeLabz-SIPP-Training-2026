/** Level 2: adds/removes quantities of a shopping-cart item. */
public class ShoppingCartDemo {
    public static void main(String[] args) {
        CartItem item = new CartItem("Headphones", 1200, 1);
        item.addItem(2);
        item.removeItem(1);
        item.displayTotalCost();
    }
}

class CartItem {
    private String itemName;
    private double price;
    private int quantity;
    public CartItem(String itemName, double price, int quantity) {
        this.itemName = itemName; this.price = price; this.quantity = quantity;
    }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void addItem(int count) { if (count > 0) quantity += count; }
    public boolean removeItem(int count) {
        if (count > 0 && count <= quantity) { quantity -= count; return true; }
        return false;
    }
    public double calculateTotalCost() { return price * quantity; }
    public void displayTotalCost() { System.out.println(itemName + " total: " + calculateTotalCost()); }
}
