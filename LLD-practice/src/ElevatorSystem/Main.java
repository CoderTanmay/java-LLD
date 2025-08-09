package ElevatorSystem;

import java.util.ArrayList;
import java.util.List;

import ElevatorSystem.ElevatorController.ElevatorControllerInstance;

public class Main {
	public static void main(String[] args) {
		List<Floor> floors = new ArrayList<>();
		for (int i = 0; i <= 5; i++) {
			floors.add(new Floor(i, new FloorPanel(new UpFloorButton(i), new DownFloorButton(i))));
		}

		ElevatorCar elevator = new ElevatorCar(5, 0);

		ElevatorController controller = ElevatorControllerInstance.getInstance();
		controller.elevators = new ArrayList<>();
		controller.elevators.add(elevator);

		Building building = new Building();
		building.controller = controller;
		building.floors = floors;

		System.out.println("User pressed UP at Floor 3");
		floors.get(3).getPanel().getUpButton().pressButton();

	}
}
