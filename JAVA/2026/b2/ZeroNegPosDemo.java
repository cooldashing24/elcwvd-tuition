class ZeroNegPosDemo
{
	public static void main(String args[])
	{
		double n = -0;
		System.out.println("Number: " + n);
		
		if (n == 0)
		{
			System.out.println("ZERO");
		}
		else if (n > 0)
		{
			System.out.println("Positive");
		}
		else
		{
			System.out.println("Negative");
		}

	}
	
}