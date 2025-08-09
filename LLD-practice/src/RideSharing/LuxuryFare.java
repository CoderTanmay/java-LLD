package RideSharing;

public class LuxuryFare implements FareStrategy {

	@Override
	public double calculcateFare(double distance, Vehicle vehicle) {
		// As its luxury fare.. meaning surge fare
		return distance * vehicle.getRatePerKm() * 1.5;
	}

}
