package RideSharing;

import java.util.ArrayList;
import java.util.List;

//Problem Statement - Design a Ride-Sharing Application
//
//
//You are tasked with designing and implementing a ride-sharing application where passengers can request rides, and drivers can be matched to them based on proximity. The application should handle different types of vehicles (such as cars, bikes, luxury cars) and support multiple fare calculation strategies. The system must notify both passengers and drivers about ride statuses and calculate the fare based on the type of ride and distance traveled.
//
//Your task is to design a clean, maintainable, and scalable solution using SOLID principles and appropriate Design Patterns. Follow the requirements carefully and ensure that your code adheres to good software design practices.
//
//Constraints
//
//The ride-matching algorithm must assign the nearest driver based on the distance between the passenger and driver.
//
//You must implement at least three fare calculation strategies: Standard, Shared, and Luxury.
//
//The system should be able to support different vehicle types: Car and Bike (with the option to extend for future vehicle types).
//
//Notifications must be sent to both the passenger and driver as the ride progresses through different statuses (pending, ongoing, completed).
//
//Expected Deliverables-
//Explanation of how SOLID principles are applied and why certain design patterns (e.g., Strategy, Observer, Mediator) were used.
//
//Source Code for the ride-sharing application with clean, modular, and maintainable code.
//
//
//Functional Requirements:
//1. Ride Request
//
//Passengers can request a ride by providing their location and the desired destination.
//The system should calculate the distance between the passenger’s location and the driver’s location.
//The system must assign the nearest available driver to the passenger.
//
//Vehicle Types:
//The system should support different vehicle types (e.g., car, bike, luxury car).
//Each vehicle type should have a different base fare per kilometer.
//
//Fare Calculation:
//The system should use different fare strategies (e.g., standard fare, shared fare, luxury fare).
//The fare should be calculated based on the distance traveled and the vehicle type.
//
//Ride Status Notifications:
//Both the passenger and the driver should be notified of ride statuses (e.g., ride started, ride completed).
//Use the Observer Pattern to notify users about ride status updates.
//
//Ride Matching:
//Drivers should be assigned to passengers based on proximity.
//After a ride is completed, the driver becomes available for new ride requests.
//
//Non-Functional Requirements:
//Scalability:
//The design should allow the system to easily add new types of vehicles and fare strategies without modifying core functionality.
//
//Maintainability:
//Adhere to SOLID principles to ensure that the system is easy to maintain and extend. Ensure that future features can be added with minimal changes to the existing codebase.
//Separation of Concerns:
//Separate the logic of fare calculation, ride matching, notifications, and user management into distinct components or classes.
//
//Extensibility:
//The system should be extensible. New vehicle types (e.g., electric scooters, vans) and new fare strategies (e.g., peak-hour pricing) should be easily added without modifying the core ride-matching logic.
public class RideSharingDriverClass {
	// Demonstrated strategy,Mediator,Observer design patterns and solid principles.
	public static void main(String[] args) throws InterruptedException {
		// Create locations
		Location passengerLocation = new Location(0, 0);
		Location driverLocation1 = new Location(1, 1);
		Location driverLocation2 = new Location(2, 2);

		// Create passenger
		Passenger passenger = new Passenger(1, "Tanmay", passengerLocation);
		Passenger passenger2 = new Passenger(1, "Amey", passengerLocation);

		// Create drivers with different vehicles
		Driver driver1 = new Driver(1001, "Imran", driverLocation1, new Car("MH04 BH 1025", VehicleType.STANDARD));
		Driver driver2 = new Driver(1002, "Ramesh", driverLocation2, new Bike("102", VehicleType.BIKE));
		Driver driver3 = new Driver(1003, "Suresh", new Location(0, 1), new LuxuryCar("LuxCar", VehicleType.LUXURY));

		// Add drivers to list
		List<Driver> drivers = new ArrayList<>();
		drivers.add(driver1);
		drivers.add(driver2);
		drivers.add(driver3);

		// Create ride request service
		RideRequestService service = new RideRequestService(drivers);

		// Request ride with different fare strategies
		System.out.println("\nRequesting standard fare ride for :" + passenger.name);
		Ride r1 = service.requestRide(passenger, new Location(0, 5), VehicleType.STANDARD, new StandardFare());
		System.out.println("\nRequesting shared fare ride for :" + passenger2.name);
		Ride r2 = service.requestRide(passenger2, new Location(0, 5), VehicleType.STANDARD, new SharedFare());
		service.onRideConfirmation(r1);
		service.onRideConfirmation(r2);

		System.out.println("\nRequesting luxury fare ride:");
		Ride r3 = service.requestRide(passenger2, new Location(0, 5), VehicleType.LUXURY, new LuxuryFare());
		service.onRideConfirmation(r3);

	}
}
