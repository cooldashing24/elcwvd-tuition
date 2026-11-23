// PrimeUsingWhileLoopDemo1.java
class PrimeUsingWhileLoopDemo1
{
	public static void main (String [] args)
	{
		int n = 1600, rem = 0;
		int start = 2, end = n - 1;
		boolean isDivided = false;
		System.out.println("#: " + n);
	
		while(start <= end)
		{
			rem = n % start;
			System.out.println(n + " % " + start + " => " + rem);
			if (rem == 0)
			{
				isDivided = true;
				break;
			}

			start++; // start = start + 1;
		}

		System.out.print(n + " is ");
		System.out.println(isDivided == true ? "not a prime" : "prime");
	}
}

