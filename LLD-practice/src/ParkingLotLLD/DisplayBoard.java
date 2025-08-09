package ParkingLotLLD;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import lombok.Getter;

public class DisplayBoard implements Observer {
	static DisplayBoard board = null;
	@Getter
	private Map<String, Integer> parkingSpots = new HashMap<>();

	@Override
	public void update(String vehicleType, int count) {
		updateFreeParkingCount(vehicleType, count);
	}

	static class DisplayBoardInstance {

		public static DisplayBoard getInstance() {
			if (board == null) {
				return board = new DisplayBoard();
			}
			return board;
		}
	}

	@SuppressWarnings("unlikely-arg-type")
	private void updateFreeParkingCount(String vehicleType, int count) {

		String parkingSpotType = getParkingSpotTypeByVehicleType(vehicleType);

		if (parkingSpotType == null)
			System.out.println("Incorrect system state ! Wrong parking spot arg passed!");
		else {
			parkingSpots.put(parkingSpotType, parkingSpots.get(parkingSpotType) + count);
			for (Entry<String, Integer> entry : parkingSpots.entrySet()) {
				System.out.println("Free parking spot count for Type :" + entry.getKey() + " is : " + entry.getValue());
			}
		}
	}

	public String getParkingSpotTypeByVehicleType(String vehicleType) {

		return switch (vehicleType) {
		case "CAR" -> "Compact";
		case "LARGE" -> "Large";
		case "MOTORCYCLE" -> "Motorcycle";
		default -> null;
		};
	}

}
