package ElevatorSystem;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ElevatorCar implements Subject {
	private int topMostFloor = 0;
	private int currentFloor = 0;
	private int bottomMostFloor = 0;
	private Direction direction = null;
	private State state = State.IDLE;
	private ElevatorDoor door;
	private Display display;
	private ElevatorPanel panel;

	private List<Observer> observers = new ArrayList<Observer>();

	// Stores upward moving destination
	private PriorityQueue<Integer> upQueue = new PriorityQueue<>();
	// Stores downward moving destination
	private PriorityQueue<Integer> downQueue = new PriorityQueue<>(Comparator.reverseOrder());

	public ElevatorCar(int topMostFloor, int bottomMostFloor) {
		initialize(topMostFloor, bottomMostFloor);
	}

	private void initialize(int topMostFloor, int bottomMostFloor) {
		this.door = new ElevatorDoor();
		this.door.setElevator(this);
		this.display = new Display();
		this.attach(display);

		List<ElevatorButton> elevatorButtons = new ArrayList<>();
		for (int i = bottomMostFloor; i <= topMostFloor; i++) {
			elevatorButtons.add(new ElevatorButton(this, i));
		}
		this.panel = new ElevatorPanel(this, elevatorButtons);

	}

	void registerExternalDestinationRequest(int floorNum, Direction dir) {
		// Elevator is moving Up and floor request is below the current floor
		// Elevator cant suddenly change dir.. it will only do so after honoring
		// the all UP requests which are pending
		if (dir == Direction.UP && floorNum <= this.currentFloor) {
			downQueue.add(floorNum);
		} else if (dir == Direction.UP && floorNum >= this.currentFloor) {
			upQueue.add(floorNum);
		}

		if (dir == Direction.DOWN && floorNum <= this.currentFloor) {
			downQueue.add(floorNum);
		} else if (dir == Direction.DOWN && floorNum >= this.currentFloor) {
			upQueue.add(floorNum);
		}

		if (this.state == State.IDLE) {
			// start moving
			move();
		}
	}

	void registerInternalDestinationRequest(int floorNum) {
		// Elevator is moving Up and floor request is below the current floor
		// Elevator cant suddenly change dir.. it will only do so after honoring
		// the all UP requests which are pending
		if (floorNum <= this.currentFloor) {
			downQueue.add(floorNum);
		} else if (floorNum >= this.currentFloor) {
			upQueue.add(floorNum);
		}
		if (this.state == State.IDLE) {
			// start moving
			move();
		}
	}

	public void move() {
		while (!upQueue.isEmpty() || !downQueue.isEmpty()) {
			if (!upQueue.isEmpty()) {
				direction = Direction.UP;
				int nextFloor = upQueue.poll();
				System.out.println("Moving up to floor " + nextFloor);
				// Update floor
				updateCurrentFloor(nextFloor);
				System.out.println("Arrived at floor " + currentFloor + ", opening door...");
			} else if (!downQueue.isEmpty()) {
				direction = Direction.DOWN;
				int nextFloor = downQueue.poll();
				System.out.println("Moving down to floor " + nextFloor);
				// Update floor
				updateCurrentFloor(nextFloor);
				System.out.println("Arrived at floor " + currentFloor + ", opening door...");
			}
		}
		direction = null;
		state = State.IDLE;
		System.out.println("Elevator is now idle at floor " + currentFloor);
	}

	void updateCurrentFloor(int floor) {
		currentFloor = floor;
		observers.forEach(obs -> obs.update(floor));
	}

	@Override
	public void attach(Observer obs) {
		observers.add(obs);

	}

	@Override
	public void detach(Observer obs) {
		observers.remove(obs);
	}

}
