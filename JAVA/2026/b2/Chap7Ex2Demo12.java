class Chap7Ex2Demo
{
	public static void main(String args[])
	{
		double showTime = 18;
		int age = 12;
		System.out.println("Show Time: " + showTime);
		System.out.println("Age: " + age);
		
		if (showTime > 12)
		{
			System.out.println("Normal Show");
			if (age > 13)
			{
				System.out.println("Adult Ticket Price 100RS.");
			}
			else
			{
				System.out.println("Child Ticket Price 50RS.");
			}
		}
		else
		{
			System.out.println("Matinee Show");
			if (age > 13)
			{
				System.out.println("Adult Ticket Price 60RS.");
			}
			else
			{
				System.out.println("Child Ticket Price 40RS.");
			}
		}	
	}
}