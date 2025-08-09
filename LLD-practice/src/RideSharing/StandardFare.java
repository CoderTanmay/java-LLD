package RideSharing;

public class StandardFare implements FareStrategy {

	@Override
	public double calculcateFare(double distance, Vehicle vehicle) {
		// TODO Auto-generated method stub
		return distance * vehicle.getRatePerKm();
	}

}
