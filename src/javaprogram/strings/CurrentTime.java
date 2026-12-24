package String;
import java.time.*;
import java.time.format.DateTimeFormatter;
public class CurrentTime {

	public static void main(String[] args) {
		LocalTime t=LocalTime.now();
		for(int i=0;i<10;i++)
		{
			System.out.println(t);
		}
		DateTimeFormatter tim=DateTimeFormatter.ofPattern("hh:mm:ss a");
		System.out.println(t.format(tim));
	}
}
