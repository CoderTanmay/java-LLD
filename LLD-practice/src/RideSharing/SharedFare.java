package RideSharing;

public class SharedFare implements FareStrategy {

	@Override
	public double calculcateFare(double distance, Vehicle vehicle) {
		// TODO Auto-generated method stub
		return distance * vehicle.getRatePerKm() * 0.5;
	}

}
