package ParkingLotLLD;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PricingService {

	private double hourlyRate = 10;
	static PricingService svc = null;

	private PricingService() {
	}

	public double calculateFare(long hours) {
		// Base fare is 10
		return hourlyRate * hours + 10;
	}

	static class PricingServiceInstance {

		public static PricingService getInstance() {
			if (svc == null) {
				return svc = new PricingService();
			}
			return svc;
		}
	}

}
