package ElevatorSystem;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ElevatorButton extends Button {
	private ElevatorCar elevator;
	private int floorNum;

	@Override
	void pressButton() {
		// TODO Auto-generated method stub

	}

}
