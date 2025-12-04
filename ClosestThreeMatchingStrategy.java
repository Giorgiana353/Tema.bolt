import java.util.*;

public class ClosestThreeMatchingStrategy implements MatchingStrategy {

    public List<VehicleOption> findOptions(List<Vehicle> vehicles, TripRequest request) {
        List<VehicleOption> result = new ArrayList<>();

        for (Vehicle v : vehicles) {
            if (v.isInTrip()) continue;

            int dist = Math.abs(v.getPosition() - request.getRiderPosition());

            if (v.getType() == VehicleType.SCOOTER) {
                Scooter s = (Scooter) v;
                if (s.getMaxRangeKm() < request.getDesiredKm() * 0.5) continue;
                double canGo = Math.min(s.getMaxRangeKm(), request.getDesiredKm());
                result.add(new VehicleOption(v, dist, canGo));
            } else {
                result.add(new VehicleOption(v, dist, null));
            }
        }

        result.sort(Comparator.comparingInt(VehicleOption::getDistance));
        return result.subList(0, Math.min(3, result.size()));
    }
}