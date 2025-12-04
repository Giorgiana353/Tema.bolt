public class TripRequest {
    private final int riderPosition;
    private final double desiredKm;

    public TripRequest(int riderPosition, double desiredKm) {
        this.riderPosition = riderPosition;
        this.desiredKm = desiredKm;
    }

    public int getRiderPosition() { return riderPosition; }
    public double getDesiredKm() { return desiredKm; }
}