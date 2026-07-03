package testing;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Datetime {
	public static void main(String[]args) {
		LocalDate date=LocalDate.now();
		System.out.println((date));
		
		System.out.println(date.getDayOfMonth());
		
		LocalDate da=LocalDate.of(2000, 06, 02);	//object of specific date
		System.out.println(date.isLeapYear());
		System.out.println("day is"+ date.getDayOfWeek());
		System.out.println(date.isAfter(da));
		System.out.println(date.isBefore(da));
		
//		LocalDate l=LocalDate.of(2000,23,03);	//Date time exception
//		System.out.println(l);
		
		LocalDate date2=date.plusMonths(2);
		System.out.println(date);
		System.out.println(date2);
		
		LocalDate date3=date.minusYears(2);
		System.out.println(date3);
		
		LocalTime time=LocalTime.now();
		System.out.println(time);
		
		String date4="12-2-2025";
		DateTimeFormatter df=DateTimeFormatter.ofPattern("d-M-y");
		LocalDate ld=LocalDate.parse(date4,df);
		System.out.println(ld);
		
		
		
	}
}
