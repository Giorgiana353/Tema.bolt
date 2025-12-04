import java.util.*;

public class BoltDemo {
    public static void run(Scanner sc) {
        BoltDispatcher dispatcher = new BoltDispatcher(new ClosestThreeMatchingStrategy());

        dispatcher.registerVehicle(new Car("C1", 10));
        dispatcher.registerVehicle(new Scooter("S1", 25, 2));
        dispatcher.registerVehicle(new Car("C2", 50));
        dispatcher.registerVehicle(new Scooter("S2", 65, 4));
        dispatcher.registerVehicle(new Car("C3", 95));

        System.out.print("Pozitia ta(1-100): ");
        int pos = Integer.parseInt(sc.nextLine());

        System.out.print("Distanta dorita(km): ");
        double km = Double.parseDouble(sc.nextLine());

        List<VehicleOption> options = dispatcher.requestTrip(new TripRequest(pos, km));

        int i = 1;
        for (VehicleOption o : options) {
            System.out.print(i++ + ". " + o.getVehicle().getType() +
                    " " + o.getVehicle().getId() +
                    " la distanta " + o.getDistance());

            if (o.getScooterCanGo() != null) {
                System.out.print(" | poate merge " + o.getScooterCanGo() + " km");
            }
            System.out.println();
        }
    }
}