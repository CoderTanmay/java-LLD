package RideSharing;

public class LuxuryCar extends Vehicle {

	public LuxuryCar(String vehicleNumber, VehicleType type) {
		super(vehicleNumber, type);
		// TODO Auto-generated constructor stub
	}

	@Override
	int getRatePerKm() {
		return 20;
	}

}
