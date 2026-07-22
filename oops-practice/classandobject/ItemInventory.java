/** Level 1: displays item information and total cost for a quantity. */
public class ItemInventory {
    public static void main(String[] args) {
        Item item = new Item("I101", "Notebook", 50);
        item.displayDetails();
        System.out.println("Cost for 3 items: " + item.calculateTotalCost(3));
    }
}

class Item {
    private String itemCode;
    private String itemName;
    private double price;
    public Item(String itemCode, String itemName, double price) {
        this.itemCode = itemCode; this.itemName = itemName; this.price = price;
    }
    public String getItemCode() { return itemCode; }
    public void setItemCode(String itemCode) { this.itemCode = itemCode; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public double calculateTotalCost(int quantity) { return price * quantity; }
    public void displayDetails() { System.out.println(itemCode + ": " + itemName + " - " + price); }
}
