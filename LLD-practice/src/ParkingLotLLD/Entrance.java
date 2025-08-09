package ParkingLotLLD;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Entrance implements Subject {

	private int entranceId;
	private Floor floor;
	private List<Observer> observerList = new ArrayList<>();

	public Entrance(int entranceId) {
		super();
		this.entranceId = entranceId;
		addObservers(DisplayBoard.DisplayBoardInstance.getInstance());
	}

	public void onEntry(Vehicle vehicle) {
		// Create parking ticket
		ParkingTicket ticket = new ParkingTicket(vehicle, new Date());
		vehicle.setTicket(ticket);
		System.out.println("Parking ticket issued to vehicle : " + vehicle.getVehicleNumber());
		// reduce the freeParkingSpots count
		notifyObservers(vehicle.getType().toString());
	}

	@Override
	public void addObservers(Observer object) {
		observerList.add(object);

	}

	@Override
	public void detachObservers(Observer object) {
		// TODO Auto-generated method stub

	}

	@Override
	public void notifyObservers(String vehicleType) {
		// TODO Auto-generated method stub
		observerList.forEach(obs -> obs.update(vehicleType, -1));
	}

	public int getEntranceId() {
		return entranceId;
	}

	public void setEntranceId(int entranceId) {
		this.entranceId = entranceId;
	}

	public Floor getFloor() {
		return floor;
	}

	public void setFloor(Floor floor) {
		this.floor = floor;
	}

	public List<Observer> getObserverList() {
		return observerList;
	}

	public void setObserverList(List<Observer> observerList) {
		this.observerList = observerList;
	}

}
