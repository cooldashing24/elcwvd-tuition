// SeasonUsingLogicalOptrDemo.java
class SeasonUsingLogicalOptrDemo
{
	public static void main(String args[])
	{
		int m = 13;
		System.out.println("Month #: " + m);
		
		if (m == 3 || m == 4 || m == 5 || m == 6)
		{
			System.out.println("Summer");
		}
		else if (m == 7 || m == 8 || m == 9 || m == 10)
		{
			System.out.println("Chomasu");
		}
		else if (m == 12 || m == 11 || m == 2 || m == 1)
		{
			System.out.println("Winter");
		}
		else
		{
			System.out.println("Invalid");
		}
	}
}










