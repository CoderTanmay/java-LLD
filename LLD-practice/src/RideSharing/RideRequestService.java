package RideSharing;

import java.util.List;
import java.util.Optional;

public class RideRequestService {

	List<Driver> drivers;

	public RideRequestService(List<Driver> drivers) {
		super();
		this.drivers = drivers;
	}

	public Ride requestRide(Passenger requestor, Location destination, VehicleType type, FareStrategy strategy) {

		double distance = requestor.curLocation.calcDistance(destination);
		Driver driver = fetchNearestDriver(destination, type);
		if (driver != null) {
			Ride ride = new Ride(distance, requestor, driver, RideStatus.REQUESTED, strategy);
			ride.registerObserver(driver);
			ride.registerObserver(requestor);
			driver.status = DriverStatus.IN_A_RIDE;
			return ride;
		} else {
			return null;
		}

	}

	public Driver fetchNearestDriver(Location destination, VehicleType type) {
		// get their location and calc their distance from the passenger location

		Optional<Driver> opt = drivers.stream()
				.filter(driver -> driver.status == DriverStatus.AVAILABLE && driver.vehicle.type == type).findFirst();
		if (opt.isEmpty())
			System.out.println("No drivers available.. please try later");
		else
			return opt.get();
		return null;

		// get free drivers
		// get the nearest one and assign him to the ride
	}

	public void onRideConfirmation(Ride ride) throws InterruptedException {
		if (ride != null) {
			System.out.println("\nRide confirmed with details : " + "Driver name : " + ride.driver.name
					+ "Passenger name : " + ride.requestor.name + "Total fare :" + ride.fare);
			ride.setStatus(RideStatus.ONGOING);
			Thread.sleep(5);
			ride.markRideToComplete();
		} else {
			System.out.println("No drivers available ! Please try again .. ");
		}

	}

}
