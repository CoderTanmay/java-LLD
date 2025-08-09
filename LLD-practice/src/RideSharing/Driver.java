package RideSharing;

public class Driver extends User implements RideObserver {

	Vehicle vehicle;
	DriverStatus status = DriverStatus.AVAILABLE;

	public Driver(int id, String name, Location curLocation, Vehicle vehicle) {
		super(id, name, curLocation);
		this.vehicle = vehicle;
	}

	@Override
	public void displayStatus(Ride ride) {
		System.out.println("Driver ride status :");
		super.displayStatus(ride);
		updateDriverStatus(ride.getStatus());
	}

	private void updateDriverStatus(RideStatus status) {
		if (RideStatus.COMPLETED == status) {
			curRide = null;
			this.status = DriverStatus.AVAILABLE;
		}
	}

	@Override
	public void update(RideStatus status) {
		System.out.println("Driver " + getName() + " notified: Ride is " + status);
	}
}
