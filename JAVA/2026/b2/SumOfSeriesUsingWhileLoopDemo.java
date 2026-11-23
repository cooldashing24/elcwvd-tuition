class SumOfSeriesUsingWhileLoopDemo
{
	public static void main (String [] args)
	{
		double start=1, end=10, res = 1;
		
		while(start <= end)
		{
			//System.out.println(start);
			res = res + start;	// to calc sum of next numb
			start = start + 1;	// start++
		}
		
		System.out.println("Sum of Series: " + res);
	}
}