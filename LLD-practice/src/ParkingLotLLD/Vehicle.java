package ParkingLotLLD;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Vehicle {

	private String vehicleNumber;
	private ParkingTicket ticket;
	private VehicleType type;
	private PaymentStrategy paymentStrategy;

	public Vehicle(String vehicleNumber, VehicleType type) {
		super();
		this.vehicleNumber = vehicleNumber;
		this.type = type;
	}

}

enum VehicleType {
	CAR, MOTORCYCLE, LARGE;
}