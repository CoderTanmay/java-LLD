package ElevatorSystem;

import ElevatorSystem.ElevatorController.ElevatorControllerInstance;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class DownFloorButton extends Button {

	private int floorNum;
	private final Direction direction = Direction.DOWN;

	@Override
	void pressButton() {
		ElevatorControllerInstance.getInstance().receiveFloorBtnRequest(floorNum, direction);
	}

}
