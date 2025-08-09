package ParkingLotLLD;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class ParkingSpot {
	private ParkingSpotType type;
	private ParkingSpotStatus status;
	private Floor floor;

	public ParkingSpot(ParkingSpotType type) {
		super();
		this.type = type;
		this.status = ParkingSpotStatus.FREE;
	}

}

enum ParkingSpotStatus {
	FREE, OCCUPIED;
}

enum ParkingSpotType {
	COMPACT, MOTORCYCLE, LARGE
}