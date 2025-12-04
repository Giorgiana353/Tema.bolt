public interface Vehicle {
    String getId();
    VehicleType getType();
    int getPosition();
    boolean isInTrip();
    void setInTrip(boolean inTrip);
}