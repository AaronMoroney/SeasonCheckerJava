package ie.atu.sw;
import java.time.*;

public class SeasonChecker {
	public String getSeason(LocalDate date) {
		Month month = date.getMonth();
		
		// switch expression, evaluates to a string
		return switch(month) {
			case FEBRUARY, MARCH, APRIL 		-> "Spring";
			case MAY, JUNE, JULY 				-> "Summer";
			case SEPTEMBER, OCTOBER 			-> "Autumn";
			case NOVEMBER, DECEMBER, JANUARY 	-> "Winter";
			default 						-> {
				// use ternary operator
				yield (month == Month.AUGUST && date.getDayOfMonth() < 20) 
					? "Holiday Season" 
					: "Autumn";
			}
		};
	}
}
