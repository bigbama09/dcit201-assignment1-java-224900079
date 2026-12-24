// Albert Nagotey | 224900079 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Legon"),
            new Taxi("GW-5678-23", 5.00, true),
            new IntercityBus("AS-9012-22", 45, 20.00, "STC"),
            new VipBus("GT-3456-25", 30, 20.00, "VIP Transport", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
