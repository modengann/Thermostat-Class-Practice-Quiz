public class Main {
    public static void main(String[] args) {
        // Living room heating up
        Thermostat livingRoom = new Thermostat("Living Room", 65, 70, "heat");
        // Office cooling down
        Thermostat office = new Thermostat("Office", 80, 75, "cool");

        System.out.println(livingRoom);
        System.out.println(office);

        // Step both thermostats 3 times
        for (int i = 0; i < 3; i++) {
            livingRoom.step();
            office.step();
        }

        System.out.println(livingRoom);
        System.out.println(office);

        // "off" mode: should not change temperature
        Thermostat bedroom = new Thermostat("Bedroom", 65, 72, "off");
        bedroom.step();
        bedroom.step();
        System.out.println(bedroom);

        // Already at target: should not change temperature
        Thermostat done = new Thermostat("Hallway", 70, 70, "heat");
        done.step();
        done.step();
        System.out.println(done);

        // Out-of-range values: should be clamped to [50, 90]
        Thermostat garage = new Thermostat("Garage", 30, 100, "heat");
        System.out.println(garage);

        // Invalid mode: should default to "off"
        Thermostat broken = new Thermostat("Basement", 60, 70, "freeze");
        broken.step();
        broken.step();
        System.out.println(broken);

        // Fahrenheit to Celsius conversions
        System.out.println("Living Room: " + livingRoom.getCelsius() + " C");
        System.out.println("Office: " + office.getCelsius() + " C");
        System.out.println("Garage: " + garage.getCelsius() + " C");
    }
}
