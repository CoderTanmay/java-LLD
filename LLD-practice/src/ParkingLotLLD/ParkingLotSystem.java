package ParkingLotLLD;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

public class ParkingLotSystem {

	@Getter
	private List<Floor> floors = new ArrayList<Floor>();

	// AddNewFloor
	void addNewFloor(Floor floor) {
		floors.add(floor);
	}

	private boolean checkIfFreeSpotsAvailable(Vehicle vehicle) {

		// check if spots are available;
		DisplayBoard board = DisplayBoard.DisplayBoardInstance.getInstance();
//		if yes let vehicle proceed;
		String parkingSpotType = board.getParkingSpotTypeByVehicleType(vehicle.getType().name());
		if (board.getParkingSpots().get(parkingSpotType) > 0) {
			return true;
		} else
			return false;

	}

	void onVehicleArrivalAtEntrance(Vehicle vehicle, Entrance entrance) {
		if (checkIfFreeSpotsAvailable(vehicle)) {
			entrance.onEntry(vehicle);
		} else {
			System.out.println("No free spots available for " + vehicle.getVehicleNumber());
		}
	}

	void onVehicleExit(Vehicle vehicle, Exit exit, PaymentStrategy strategy) {

		exit.onExit(vehicle, strategy);

	}

}
