package ElevatorSystem;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CloseDoorButton extends Button {
	private ElevatorDoor door;

	@Override
	void pressButton() {
		door.closeDoor();
	}
}
