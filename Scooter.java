public class Scooter implements Vehicle {
    private final String id;
    private final int position;
    private final double maxRangeKm;
    private boolean inTrip;

    public Scooter(String id, int position, double maxRangeKm) {
        this.id = id;
        this.position = position;
        this.maxRangeKm = maxRangeKm;
    }

    public String getId() { return id; }
    public VehicleType getType() { return VehicleType.SCOOTER; }
    public int getPosition() { return position; }
    public double getMaxRangeKm() { return maxRangeKm; }
    public boolean isInTrip() { return inTrip; }
    public void setInTrip(boolean inTrip) { this.inTrip = inTrip; }
}