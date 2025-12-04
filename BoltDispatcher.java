import java.util.*;

public class BoltDispatcher {
    private final List<Vehicle> vehicles = new ArrayList<>();
    private final MatchingStrategy strategy;

    public BoltDispatcher(MatchingStrategy strategy) {
        this.strategy = strategy;
    }

    public void registerVehicle(Vehicle v) {
        vehicles.add(v);
    }

    public List<VehicleOption> requestTrip(TripRequest request) {
        return strategy.findOptions(vehicles, request);
    }
}