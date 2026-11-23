class CountDigitsDemo
{
	public static void main(String[] args)
	{
		int og = 325;
		int n = og;
		
		System.out.println("Original #: " + og);
		int count = 0;
		while (n > 0)
		{
			n = n / 10;
			count++;
		}
		
		System.out.println("Total Digits: " + count);
		
		
	}
}