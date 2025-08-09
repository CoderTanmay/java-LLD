package ElevatorSystem;

import ElevatorSystem.ElevatorController.ElevatorControllerInstance;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UpFloorButton extends Button {

	private int floorNum;
	private final Direction direction = Direction.UP;

	@Override
	void pressButton() {
		ElevatorControllerInstance.getInstance().receiveFloorBtnRequest(floorNum, direction);
	}

}
