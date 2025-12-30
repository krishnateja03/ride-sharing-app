
public class Main {
    public static void main(String[] args) {
        Rider rider = new Rider("Alice", "555-6789", "alice555@outlook.com");
        RideService rideService = new RideService();
        // in a real world, these locations would be coordinates or addresses
        Ride ride = rideService.requestRide(rider, "123 Main St", "456 Elm St");
        if(ride != null) {
            System.out.println("Ride requested successfully!");
            System.out.println("Rider: " + ride.getRider().getName());
            System.out.println("Pickup Location: " + ride.getPickupLocation());
            System.out.println("Dropoff Location: " + ride.getDropoffLocation());
            System.out.println("Driver: " + ride.getDriver().getName());
            System.out.println("Ride Status: " + ride.getStatus());
            ride.getDriver().acceptRide(ride);
            System.out.println("Ride Status after acceptance: " + ride.getStatus());
            ride.getDriver().startRide(ride);
            System.out.println("Ride Status after starting: " + ride.getStatus());
            ride.getDriver().completeRide(ride);
            System.out.println("Ride Status after completion: " + ride.getStatus());
            double fare = rideService.calculateFare(ride);
            System.out.println("Total Fare: $" + fare);
            ride.setStatus(RideStatus.PAID);
            System.out.println("Ride Status after payment: " + ride.getStatus());
        }
    }
}
