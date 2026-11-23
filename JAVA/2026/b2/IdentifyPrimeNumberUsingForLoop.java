class IdentifyPrimeNumberUsingForLoop
{
	public static void main(String[] args)
	{
		int n = 181, rem = 0;
		for (int i = 2; i < n; i++)
		{
			rem = n % i;
			System.out.println(n + " % " + i + " : " + rem);
			
			if (rem == 0)
			{
				break;
			}
		}
		
		System.out.print(n);
		System.out.println(rem == 0 ? " is non-prime" : " is prime");
		/*
		if (rem == 0)
		{
			System.out.println("Non - prime");
		}
		else
		{
			System.out.println("Prime");
		}*/
	}
}