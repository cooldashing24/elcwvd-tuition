// Chap7Ex3Demo2.java
class Chap7Ex3Demo2
{
	public static void main (String[] args)
	{
		double sub1 = 6.750, sub2 = 55, sub3 = 78.50;
		
		System.out.println("Subject1: " + sub1);
		System.out.println("Subject2: " + sub2);
		System.out.println("Subject3: " + sub3);
		
		double total = sub1 + sub2 + sub3;
		System.out.println("Total: " + total);

		double per = ( total / 300 ) * 100;
		System.out.println("Percentage: " + per);
	
		if (sub1 < 33 || sub2 < 33 || sub3 < 33)
		{
			System.out.println("Grade: F");
			return;
		}
		
		if (per >= 70)
		{
			System.out.println("Grade: A");
		}
		else if (per >= 60)
		{
			System.out.println("Grade: B");
		}
		else if (per >= 50)
		{
			System.out.println("Grade: C");
		}
		else if (per >= 33)
		{
			System.out.println("Grade: D");
		}
		else
		{
			System.out.println("Grade: F");
			System.out.println("Grade: Jalsa kar baapu jjalsa kar");
		}
		
	}
}













