package String;
import java.time.*;
import java.time.format.*;
public class DateTimeFormat {

	public static void main(String[] args) {
		LocalDate date=LocalDate.now();
		System.out.println(date);
		DateTimeFormatter p=DateTimeFormatter.ofPattern("dd-MMMM-yyyy");
		System.out.println(date.format(p));
	}
	

}
