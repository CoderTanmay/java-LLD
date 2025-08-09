package ParkingLotLLD;

public class CreditCardPayment extends PaymentStrategy {

	@Override
	public boolean pay(double amount) {
		System.out.println("Paying by credit card .. Total amount being deducted is :" + amount);
		return true;
	}

}
