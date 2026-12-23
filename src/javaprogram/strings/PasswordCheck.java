package stringlearning;
import java.util.regex.*;
import java.util.*;

import java.util.*;

public class password_valid_or_not {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Password");
		String password = sc.nextLine();

		if (password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*[^a-zA-Z0-9]).{8,}$")) {
			System.out.println("Valid Password");
		} else {
			System.out.println("Invalid");
		}
	}

}