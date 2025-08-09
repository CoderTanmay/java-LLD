package ParkingLotLLD;

public interface Subject {

	void addObservers(Observer obs);

	void detachObservers(Observer obs);

	void notifyObservers(String vehicleType);
}
