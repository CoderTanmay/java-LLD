package RideSharing;

public class Passenger extends User implements RideObserver {

	public Passenger(int id, String name, Location curLocation) {
		super(id, name, curLocation);
	}

	@Override
	public void displayStatus(Ride ride) {
		System.out.println("Passenger status :");
		super.displayStatus(ride);
	}

	@Override
	public String toString() {
		return "Passenger [id=" + id + ", name=" + name + ", curLocation=" + curLocation + ", rides=" + rides
				+ ", curRide=" + curRide + ", getId()=" + getId() + ", getName()=" + getName() + ", getCurLocation()="
				+ getCurLocation() + ", getRides()=" + getRides() + ", getCurRide()=" + getCurRide() + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

	@Override
	public void update(RideStatus status) {
		System.out.println("Passenger " + getName() + " notified: Ride is " + status);
	}
}