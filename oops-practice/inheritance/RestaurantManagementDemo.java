/** Hybrid inheritance using the Worker interface. */
public class RestaurantManagementDemo {
    public static void main(String[] args) {
        Worker chef = new Chef("Meera", 1);
        Worker waiter = new Waiter("Arjun", 2);
        chef.performDuties();
        waiter.performDuties();
    }
    interface Worker { void performDuties(); }
    static class Person {
        protected final String name;
        protected final int id;
        Person(String name, int id) { this.name = name; this.id = id; }
    }
    static class Chef extends Person implements Worker {
        Chef(String name, int id) { super(name, id); }
        @Override public void performDuties() { System.out.println(name + " prepares meals."); }
    }
    static class Waiter extends Person implements Worker {
        Waiter(String name, int id) { super(name, id); }
        @Override public void performDuties() { System.out.println(name + " serves customers."); }
    }
}
