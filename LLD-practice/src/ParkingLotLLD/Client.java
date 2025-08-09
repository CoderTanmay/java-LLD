package ParkingLotLLD;

import java.util.ArrayList;
import java.util.List;

public class Client {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		// Add Building + Add Floors
		ParkingLotSystem sytem = new ParkingLotSystem();
		// ParkingSpots
		ParkingSpot spot1 = new CompactSpot();
		ParkingSpot spot2 = new CompactSpot();
		ParkingSpot spot3 = new LargeSpot();
		List<ParkingSpot> spotList = new ArrayList<>();
		spotList.add(spot1);
		spotList.add(spot2);
		spotList.add(spot3);
		// Initialize Display Board
		DisplayBoard board = DisplayBoard.DisplayBoardInstance.getInstance();
		board.getParkingSpots().put("Compact", 2);
		board.getParkingSpots().put("Large", 1);
		// Vehicle
		Car dzire = new Car("MH04-BH 1385");
		Car fortuner = new Car("Fortuner 101");
		LargeMotorVehicle lmv1 = new LargeMotorVehicle("TRUCK 505");
		LargeMotorVehicle lmv2 = new LargeMotorVehicle("VAN 420");

		// Entrances
		Entrance e1 = new Entrance(1);
		List<Entrance> entranceList = new ArrayList<>();
		entranceList.add(e1);
		// exit
		Exit ex1 = new Exit(10001);
		List<Exit> exitList = new ArrayList<>();
		exitList.add(ex1);

		Floor floor = new Floor(1, spotList, entranceList, exitList);
		sytem.addNewFloor(floor);
		sytem.onVehicleArrivalAtEntrance(dzire, e1);
		sytem.onVehicleArrivalAtEntrance(lmv1, e1);
		sytem.onVehicleArrivalAtEntrance(lmv2, e1);

		Thread.sleep(5);
		sytem.onVehicleExit(dzire, ex1, new CreditCardPayment());
		sytem.onVehicleArrivalAtEntrance(fortuner, e1);
		sytem.onVehicleExit(fortuner, ex1, new AutomaticPanel());

		// Add entrance & exit on floor
		// Add parking spots for each floor
		// Max capacity per floor
		// Vehicle can enter parking lot if there are free spots
		// Vehicle type based free spots
		// Assign the floor and parking spot for vehicle after entry
		// Parking spot assignment to be a manual process
		// After vehicle enters assign a parking ticket to vehicle
		// parking ticket to have entry & exit times with vehicle details
		// exit ? on exit vehicle needs to PAY with either automated or to agent
		// Fare to be calculated based on hourly rates say 30rs per hour
		// Automatic assuming vehicle is registered and has wallet balance
		// Manual might mean card / cash
		// On payment success the assigned parking ticket status shud be paid
		// Parking ticket status -> Payment_pending / Paid
		// on exit the free spot count to be increased by 1

	}

}
