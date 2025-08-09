package RideSharing;

import java.util.ArrayList;
import java.util.List;

public class Ride {

	double distance;
	Passenger requestor;
	Driver driver;
	RideStatus status;
	double fare;
	FareStrategy fareStrategy;

	public Ride(double distance, Passenger requestor, Driver driver, RideStatus status, FareStrategy fareStrategy) {
		super();
		this.distance = distance;
		this.requestor = requestor;
		this.driver = driver;
		this.status = status;
		this.fareStrategy = fareStrategy;
		this.fare = getTotalFare();
	}

	private List<RideObserver> observers = new ArrayList<>();

	public void registerObserver(RideObserver observer) {
		observers.add(observer);
	}

	private void notifyObservers() {
		for (RideObserver observer : observers) {
			observer.update(status);
		}
	}

	public void markRideToComplete() {
		this.requestor.rides.add(this);
		this.driver.rides.add(this);
		this.driver.status = DriverStatus.AVAILABLE;
		this.updateRideStatus(RideStatus.COMPLETED);
	}

	public double getTotalFare() {
		return this.fareStrategy.calculcateFare(distance, driver.vehicle);
	}

	public void updateRideStatus(RideStatus status) {
		this.status = status;
		notifyObservers();
	}

	public double getDistance() {
		return distance;
	}

	public void setDistance(double distance) {
		this.distance = distance;
	}

	public Passenger getRequestor() {
		return requestor;
	}

	public void setRequestor(Passenger requestor) {
		this.requestor = requestor;
	}

	public Driver getDriver() {
		return driver;
	}

	public void setDriver(Driver driver) {
		this.driver = driver;
	}

	public RideStatus getStatus() {
		return status;
	}

	public void setStatus(RideStatus status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Ride [distance=" + distance + ", requestor=" + requestor + ", driver=" + driver + ", status=" + status
				+ ", fare=" + fare + "]";
	}

}
