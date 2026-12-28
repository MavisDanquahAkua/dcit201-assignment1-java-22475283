
/*
 * Name: [Your Full Name]
 * Student ID: 22475283
 * Question: 2 - Inheritance
 */

public class VehicleTest {
    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Accra to Madina"),
            new Taxi("GR-5678-24", 4.00, true),
            new IntercityBus("GR-9012-24", 45, 10.00, "STC"),
            new VipBus("GR-3456-24", 30, 10.00, "VIP Jeoun", true)
        };

        System.out.println("TRANSPORT FARE TEST");
        System.out.println("-------------------");

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));
            System.out.println();
        }
    }
}
