package RideSharing;

public class Car extends Vehicle {

	public Car(String vehicleNumber, VehicleType type) {
		super(vehicleNumber, type);
		// TODO Auto-generated constructor stub
	}

	@Override
	int getRatePerKm() {
		return 12;
	}

}
