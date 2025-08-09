package RideSharing;

public class Bike extends Vehicle {

	public Bike(String vehicleNumber, VehicleType type) {
		super(vehicleNumber, type);
		// TODO Auto-generated constructor stub
	}

	@Override
	int getRatePerKm() {
		// TODO Auto-generated method stub
		return 8;
	}

}
