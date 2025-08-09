package ElevatorSystem;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class OpenDoorButton extends Button {

	private ElevatorDoor door;

	@Override
	void pressButton() {
		door.openDoor();
	}

}
