package ElevatorSystem;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ElevatorDoor {
	private ElevatorCar elevator;
	private DoorState state = DoorState.CLOSE;

	void openDoor() {
		if (this.elevator.getState() == State.IDLE && this.state == DoorState.CLOSE) {
			System.out.println("Opening the door!");
		} else {
			System.out.println("Cannot Open the door!");
		}
	}

	void closeDoor() {
		if (this.elevator.getState() == State.IDLE && this.state == DoorState.OPEN) {
			System.out.println("Closing the door !");
		} else {
			System.out.println("Door is already closed!");
		}
	}
}
