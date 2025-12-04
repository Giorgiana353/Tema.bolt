public class Car implements Vehicle {
    private final String id;
    private final int position;
    private boolean inTrip;

    public Car(String id, int position) {
        this.id = id;
        this.position = position;
    }

    public String getId() { return id; }
    public VehicleType getType() { return VehicleType.CAR; }
    public int getPosition() { return position; }
    public boolean isInTrip() { return inTrip; }
    public void setInTrip(boolean inTrip) { this.inTrip = inTrip; }
}