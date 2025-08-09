package ParkingLotLLD;

public class AutomaticPanel extends PaymentStrategy {

	@Override
	public boolean pay(double amount) {
		System.out.println("Paying by fastag .. Total amount being deducted is :" + amount);
		return true;
	}

}
