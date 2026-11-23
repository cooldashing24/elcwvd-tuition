class WhileLoopEvenDemo1
{
	public static void main(String[] args)
	{
		// Even Series
		int start = 44;	// counter
		int end = 60;
		// 1 * 2 * 3 * 4 * 5 = 120	// Facto
		// 1 + 2 + 3 + 4 + 5 = 15	// Sum
		int rem = start % 2;
		if (rem != 0)
		{
			start++;
		}
		
		while(start <= end)
		{
			System.out.println(start);
			start += 2;
		}

		
	}
}