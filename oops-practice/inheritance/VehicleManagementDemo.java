/** Hybrid inheritance: classes extend Vehicle and PetrolVehicle implements an interface. */
public class VehicleManagementDemo {
    public static void main(String[] args) {
        ElectricVehicle electric = new ElectricVehicle("Nexon EV", 120);
        PetrolVehicle petrol = new PetrolVehicle("City", 180);
        electric.charge();
        petrol.refuel();
    }

    interface Refuelable { void refuel(); }
    static class Vehicle {
        protected final String model;
        protected final int maxSpeed;
        Vehicle(String model, int maxSpeed) { this.model = model; this.maxSpeed = maxSpeed; }
    }
    static class ElectricVehicle extends Vehicle {
        ElectricVehicle(String model, int maxSpeed) { super(model, maxSpeed); }
        void charge() { System.out.println(model + " is charging."); }
    }
    static class PetrolVehicle extends Vehicle implements Refuelable {
        PetrolVehicle(String model, int maxSpeed) { super(model, maxSpeed); }
        @Override public void refuel() { System.out.println(model + " is being refueled."); }
    }
}
