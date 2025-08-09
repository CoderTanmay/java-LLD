package ParkingLotLLD;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Exit implements Subject {

	private int exitId;
	private Floor floor;
	private List<Observer> observerList = new ArrayList<>();

	public Exit(int exitId) {
		super();
		this.exitId = exitId;
		addObservers(DisplayBoard.DisplayBoardInstance.getInstance());
	}

	public void onExit(Vehicle vehicle, PaymentStrategy strategy) {
		// get parking ticket from vehicel
		ParkingTicket ticket = vehicle.getTicket();
		if (ticket == null) {
			System.out.println("Invalid Condition !Vehicle wasnt issued any parking ticket !");
			return;
		}
		// assign cur time to tickets exit time
		ticket.setExitTime(new Date());
		// calculate totalfare
		double fare = ticket.getTotalFare();
		System.out.println("Total amount to be paid by :" + vehicle.getVehicleNumber() + "is :" + fare);
		// trigger payment
		boolean paymentStatus = strategy.pay(fare);
		if (paymentStatus)
			ticket.setStatus(PaymentStatus.PAID);
		// on payment success increase the parking spot count
		notifyObservers(vehicle.getType().toString());
	}

	@Override
	public void addObservers(Observer obs) {
		// TODO Auto-generated method stub
		observerList.add(obs);
	}

	@Override
	public void detachObservers(Observer obs) {
		// TODO Auto-generated method stub

	}

	@Override
	public void notifyObservers(String vehicleType) {
		// TODO Auto-generated method stub
		observerList.forEach(obs -> obs.update(vehicleType, 1));
	}
}
