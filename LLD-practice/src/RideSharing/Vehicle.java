package RideSharing;

public abstract class Vehicle {

	String vehicleNumber;
	String insuranceId;
	VehicleStatus status;
	VehicleType type;

	public Vehicle(String vehicleNumber, VehicleType type) {
		super();
		this.vehicleNumber = vehicleNumber;
		this.type = type;
	}

	abstract int getRatePerKm();

	public String getVehicleNumber() {
		return vehicleNumber;
	}

	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}

	public String getInsuranceId() {
		return insuranceId;
	}

	public void setInsuranceId(String insuranceId) {
		this.insuranceId = insuranceId;
	}

	public VehicleStatus getStatus() {
		return status;
	}

	public void setStatus(VehicleStatus status) {
		this.status = status;
	}

}
