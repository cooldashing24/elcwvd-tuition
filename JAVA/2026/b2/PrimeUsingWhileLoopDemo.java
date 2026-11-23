// PrimeUsingWhileLoopDemo.java
class PrimeUsingWhileLoopDemo
{
	public static void main (String [] args)
	{
		int n = 11;
		boolean isDivided = false;
		int start = 2, end = n - 1;
		int rem = 0;
		System.out.println("#: " + n);
		
		while(start <= end)
		{
			rem = n % start;
	System.out.println(n + " % " + start + " = " + rem);
			
			if (rem == 0)
			{
				isDivided = true;
				break;
			}

			start++; // start = start + 1;
		}

		System.out.print(n + " is ");
		System.out.println(isDivided == true ? "non-prime" : "prime");

	}
}