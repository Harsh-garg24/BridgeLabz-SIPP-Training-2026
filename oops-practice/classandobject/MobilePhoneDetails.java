/** Level 1: displays the characteristics of a mobile phone. */
public class MobilePhoneDetails {
    public static void main(String[] args) {
        MobilePhone phone = new MobilePhone("Samsung", "Galaxy S24", 74999);
        phone.displayDetails();
    }
}

class MobilePhone {
    private String brand;
    private String model;
    private double price;
    public MobilePhone(String brand, String model, double price) {
        this.brand = brand; this.model = model; this.price = price;
    }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public void displayDetails() { System.out.println(brand + " " + model + " - " + price); }
}
