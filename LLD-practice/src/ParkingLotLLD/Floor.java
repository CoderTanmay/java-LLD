package ParkingLotLLD;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Floor {

	private int floorNum;
	private List<ParkingSpot> parkingSpots;
	private int availableSpots;
	private List<Entrance> entrances;
	private List<Exit> exits;

	public Floor(int floorNum, List<ParkingSpot> parkingSpots, List<Entrance> entrances, List<Exit> exits) {
		super();
		this.floorNum = floorNum;
		this.parkingSpots = parkingSpots;
		this.availableSpots = parkingSpots.size();
		this.entrances = entrances;
		this.exits = exits;
		entrances.forEach(e -> e.setFloor(this));
		exits.forEach(e -> e.setFloor(this));
		parkingSpots.forEach(p -> p.setFloor(this));
	}

}
