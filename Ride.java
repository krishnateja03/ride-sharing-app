public class Ride {
    private String rideId;
    private Rider rider;
    private Driver driver;
    private String pickupLocation;
    private String dropoffLocation;
    private RideStatus status;

    public Ride(Rider rider, String pickupLocation, String dropoffLocation) {
        this.rider = rider;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.rideId = java.util.UUID.randomUUID().toString();
        this.status = RideStatus.REQUESTED;
    }

    public String getRideId() {
        return rideId;
    }

    public Rider getRider() {
        return rider;
    }

    public void setRider(Rider rider) {
        this.rider = rider;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public String getDropoffLocation() {
        return dropoffLocation;
    }

    public RideStatus getStatus() {
        return status;
    }

    public void setStatus(RideStatus status) {
        this.status = status;
    }
}
