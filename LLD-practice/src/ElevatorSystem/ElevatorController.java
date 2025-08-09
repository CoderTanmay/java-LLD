package ElevatorSystem;

import java.util.List;

public class ElevatorController {
	private static ElevatorController controller;
	List<ElevatorCar> elevators;

	private ElevatorController() {
	}

	static class ElevatorControllerInstance {

		public static ElevatorController getInstance() {
			if (controller == null) {
				return controller = new ElevatorController();
			}
			return controller;
		}
	}

	public void receiveFloorBtnRequest(int requestedFloor, Direction dir) {
		ElevatorCar bestElevator = null;
		int minDist = Integer.MAX_VALUE;
		for (ElevatorCar elevator : elevators) {
			// Elevator is moving Up and floor request is below the current floor
			// Elevator cant suddenly change dir.. it will only do so after honoring
			// the all UP requests which are pending
			if (dir == Direction.UP) {
				if (dir == elevator.getDirection()) {
					if (requestedFloor >= elevator.getCurrentFloor()) {
						if (requestedFloor - elevator.getCurrentFloor() < minDist) {
							bestElevator = elevator;
						}

					}
				}
			}
			if (dir == Direction.DOWN) {
				if (dir == elevator.getDirection()) {
					if (requestedFloor <= elevator.getCurrentFloor()) {
						if (requestedFloor - elevator.getCurrentFloor() < minDist) {
							bestElevator = elevator;
						}
					}
				}
			}
			if (bestElevator == null) {
				// Default
				bestElevator = elevators.get(0);
			}

		}
		// add floor request in elevator
		bestElevator.registerExternalDestinationRequest(requestedFloor, dir);

	}

	public void receiveInternalRequest(ElevatorCar elevator, int floor) {
		elevator.registerInternalDestinationRequest(floor);
	}
}
