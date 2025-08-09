package RideSharing;

public class Location {

	double latitude;
	double longitude;

	public Location(double latitude, double longitude) {
		super();
		this.latitude = latitude;
		this.longitude = longitude;
	}

	public double calcDistance(Location to) {
		double dx = this.latitude - to.latitude;
		double dy = this.longitude - to.longitude;
		return dx * dx + dy * dy;
	}
}
