package day2;

import java.time.Month;
import java.util.Scanner;

public class CheckdaysInMonth {

	public static void main(String[] args) {
		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the month: ");
			
			String monthInput = sc.next();
			Months input;
			
			try {
				input = Months.valueOf(monthInput);
			}catch(IllegalArgumentException e) {
				throw new InvalidMonthException("Not a valid month: " + monthInput);
			}
			
			int numberOfDaysOfInputMonth = switch(input) {
				case Jan, Mar, May, Jul, Aug, Oct, Dec -> 31;
				case Feb -> 28;
				case Apr, Jun, Sep, Nov -> 30;
			};
			System.out.println("Number of Days in " + input + " is " + numberOfDaysOfInputMonth);
		}catch (InvalidMonthException e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("Program executed successfully");
		}
	}

}
