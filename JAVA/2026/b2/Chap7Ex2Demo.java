// Chap7Ex2Demo.java

class Chap7Ex2Demo
{
	public static void main(String[] args)
	{
		byte age = 14;
		double shwTime = 12.5;
		
		if (shwTime >= 12)
		{
			System.out.println("Normal");
			if (age > 13)
			{
				System.out.println("Adult");
				System.out.println("Movie Ticket: 100 Rs");
			}
			else
			{
				System.out.println("Child");
				System.out.println("Movie Ticket: 60 Rs");
			}
			
		}
		else
		{
			System.out.println("Matinee");
			if (age > 13)
			{
				System.out.println("Adult");
				System.out.println("Movie Ticket: 50 Rs");
			}
			else
			{
				System.out.println("Child");
				System.out.println("Movie Ticket: 40 Rs");
			}
			
		}
	}
}






