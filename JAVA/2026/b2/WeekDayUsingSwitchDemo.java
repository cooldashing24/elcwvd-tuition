// WeekDayUsingSwitchDemo.java
class WeekDayUsingSwitchDemo
{
	public static void main(String[] args)
	{
		int wk = 8;
		System.out.println("Weekday #: " + wk);
		
		switch(wk)
		{
			case 1:
				System.out.println("Monday");
			break;

			case 2:
				System.out.println("Tuesday");
			break;
			
			case 3:
				System.out.println("Wednesday");
			break;
			
			case 4:
				System.out.println("Thursday");
			break;
			
			case 5:
				System.out.println("Friday");
			break;
			
			case 6:
				System.out.println("Saturday");
			break;
			
			case 7:
				System.out.println("Sunday");
			break;
			
			default:
				System.out.println("Invalid");
			break;
		}
		
		System.out.println("Outside Switch");
	}
}