package day2;

public interface Bookable {
	default  void book() {
		System.out.println("Booking confirmed");
	}
}
