import java.util.List;

public interface MatchingStrategy {
    List<VehicleOption> findOptions(java.util.List<Vehicle> vehicles, TripRequest request);
}