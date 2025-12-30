public class Driver {
    private String name;
    private String licenseNumber;
    private String phoneNumber;

    public Driver(String name, String licenseNumber, String phoneNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void acceptRide(Ride ride) {
        ride.setDriver(this);
        ride.setStatus(RideStatus.ACCEPTED);
    }

    public void startRide(Ride ride) {
        ride.setStatus(RideStatus.IN_PROGRESS);
    }

    public void completeRide(Ride ride) {
        ride.setStatus(RideStatus.COMPLETED);
    }


}
