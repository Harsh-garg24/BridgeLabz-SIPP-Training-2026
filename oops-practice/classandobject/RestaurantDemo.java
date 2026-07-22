/** Demonstrates Restaurant objects for a food delivery application. */
public class RestaurantDemo {
    public static void main(String[] args) {
        Restaurant italianDelight = new Restaurant("Italian Delight", "Downtown",
                new String[]{"Pizza", "Pasta", "Burger"});
        Restaurant tokyoTreats = new Restaurant("Tokyo Treats", "Uptown",
                new String[]{"Sushi", "Ramen", "Tempura"});

        italianDelight.displayDetails();
        tokyoTreats.displayDetails();
        System.out.println("Is Pasta available? " + italianDelight.isFoodAvailable("Pasta"));
        System.out.println("Is Sushi available? " + italianDelight.isFoodAvailable("Sushi"));
    }
}

class Restaurant {
    private String name;
    private String location;
    private String[] foodItems;

    public Restaurant(String name, String location, String[] foodItems) {
        this.name = name;
        this.location = location;
        this.foodItems = foodItems;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String[] getFoodItems() { return foodItems.clone(); }
    public void setFoodItems(String[] foodItems) { this.foodItems = foodItems.clone(); }

    public void displayDetails() {
        System.out.println("Restaurant: " + name + " | Location: " + location);
        System.out.println("Food items: " + String.join(", ", foodItems));
    }

    public boolean isFoodAvailable(String food) {
        for (String item : foodItems) {
            if (item.equalsIgnoreCase(food)) return true;
        }
        return false;
    }
}
