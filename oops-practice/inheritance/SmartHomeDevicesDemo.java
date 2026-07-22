/** A Device base class with a specialized Thermostat. */
public class SmartHomeDevicesDemo {
    public static void main(String[] args) {
        new Thermostat("TH-12", "ON", 23.5).displayStatus();
    }
    static class Device {
        protected final String deviceId, status;
        Device(String deviceId, String status) { this.deviceId = deviceId; this.status = status; }
    }
    static class Thermostat extends Device {
        private final double temperatureSetting;
        Thermostat(String deviceId, String status, double temperatureSetting) {
            super(deviceId, status); this.temperatureSetting = temperatureSetting;
        }
        void displayStatus() {
            System.out.println("Device: " + deviceId + ", Status: " + status + ", Temperature: " + temperatureSetting + " C");
        }
    }
}
