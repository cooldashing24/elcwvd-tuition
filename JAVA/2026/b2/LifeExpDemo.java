/*
currentAge = 17
expectedAge = 90

remDays
remWeeks
remMonths
remYears
*/

// LifeExpDemo.java
class LifeExpDemo
{
	public static void main(String[] args)
	{
		int currentAge = 17;
		System.out.println("Current Age: "  + currentAge);
		int expectedAge = 90;
		System.out.println("Expected: "  + expectedAge);
		
		int remYears = expectedAge - currentAge;
		System.out.println("Remaining Years: "  + remYears);

		int remMonths = remYears * 12;
		System.out.println("#Months: "  + remMonths);
		
		int remWeeks = remYears * 52;
		System.out.println("#Weeks: "  + remWeeks);
		
		int remDays = remYears * 365;
		System.out.println("#Days: "  + remDays);
	}
}



