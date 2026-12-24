package String;
import java.time.*;
import java.time.format.*;
public class DateTime {
	public static void main(String[] args) {
		LocalDate date=LocalDate.now();
		System.out.println(date);
		DateTimeFormatter p=DateTimeFormatter.ofPattern("dd-MMMM-yyyy");
		System.out.println(date.format(p));
		LocalTime t=LocalTime.now();
		DateTimeFormatter tim=DateTimeFormatter.ofPattern("hh:mm:ss a");
		System.out.println(t.format(tim));
	}
}