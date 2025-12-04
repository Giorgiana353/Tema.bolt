public class VehicleOption {
    private final Vehicle vehicle;
    private final int distance;
    private final Double scooterCanGo;

    public VehicleOption(Vehicle vehicle, int distance, Double scooterCanGo) {
        this.vehicle = vehicle;
        this.distance = distance;
        this.scooterCanGo = scooterCanGo;
    }

    public Vehicle getVehicle() { return vehicle; }
    public int getDistance() { return distance; }
    public Double getScooterCanGo() { return scooterCanGo; }
}