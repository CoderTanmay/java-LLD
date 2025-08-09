package ElevatorSystem;

public class Display implements Observer {

	@Override
	public void update(int floorNum) {
		System.out.println("Current floor is being displayed as :" + floorNum);
	}
}
