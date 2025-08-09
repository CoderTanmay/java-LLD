package ElevatorSystem;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ElevatorPanel {

	private ElevatorCar elevator;
	private List<ElevatorButton> elevatorButtons;
	private OpenDoorButton openDoorBtn;
	private CloseDoorButton closeDoorBtn;

	public ElevatorPanel(ElevatorCar elevator, List<ElevatorButton> elevatorButtons) {
		this.elevator = elevator;
		this.elevatorButtons = elevatorButtons;
		this.openDoorBtn = new OpenDoorButton(elevator.getDoor());
		this.closeDoorBtn = new CloseDoorButton(elevator.getDoor());
	}
}
