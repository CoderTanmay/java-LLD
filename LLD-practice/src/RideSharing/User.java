package RideSharing;

import java.util.ArrayList;
import java.util.List;

public abstract class User {

	int id;
	String name;
	Location curLocation;
	List<Ride> rides;

	Ride curRide;

	public void displayStatus(Ride ride) {
		System.out.println("Ride status is " + ride.getStatus());
	}

	public User(int id, String name, Location curLocation) {
		super();
		this.id = id;
		this.name = name;
		this.curLocation = curLocation;
		this.rides = new ArrayList<>();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Location getCurLocation() {
		return curLocation;
	}

	public void setCurLocation(Location curLocation) {
		this.curLocation = curLocation;
	}

	public List<Ride> getRides() {
		return rides;
	}

	public void setRides(List<Ride> rides) {
		this.rides = rides;
	}

	public Ride getCurRide() {
		return curRide;
	}

	public void setCurRide(Ride curRide) {
		this.curRide = curRide;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", curLocation=" + curLocation + ", rides=" + rides + ", curRide="
				+ curRide + ", getId()=" + getId() + ", getName()=" + getName() + ", getCurLocation()="
				+ getCurLocation() + ", getRides()=" + getRides() + ", getCurRide()=" + getCurRide() + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

}
