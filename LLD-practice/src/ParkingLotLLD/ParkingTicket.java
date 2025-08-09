package ParkingLotLLD;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParkingTicket {

	private Vehicle vehicle;
	private Date entryTime;
	private Date exitTime;
	private PaymentStatus status;
	private double parkingFare;

	public ParkingTicket(Vehicle vehicle, Date entryTime) {
		super();
		this.vehicle = vehicle;
		this.entryTime = entryTime;
		this.status = PaymentStatus.PENDING;
	}

	public double getTotalFare() {
		LocalDateTime start = entryTime.toInstant().atZone(ZoneId.systemDefault()) // convert to ZonedDateTime
				.toLocalDateTime(); // extract LocalDateTime

		LocalDateTime end = exitTime.toInstant().atZone(ZoneId.systemDefault()) // convert to ZonedDateTime
				.toLocalDateTime(); // extract LocalDateTime

		Duration duration = Duration.between(start, end);
		long hours = duration.toHours();
		return PricingService.PricingServiceInstance.getInstance().calculateFare(hours);
	}

}

enum PaymentStatus {
	PAID, PENDING;
}