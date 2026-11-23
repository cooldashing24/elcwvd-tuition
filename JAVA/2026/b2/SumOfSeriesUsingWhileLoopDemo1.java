1 * 2 * 3 * 4 * 5 = 120


// SumOfSeriesUsingWhileLoopDemo1.java
class SumOfSeriesUsingWhileLoopDemo1
{
	public static void main (String [] args)
	{
		double start = 1, end = 5;
		double res = 0;
		
		while (start <= end)
		{
			// System.out.println(res + " : " + start);
			res += start;	// res = res + start;
			++start;	//start = start + 1; or start += 1; or start++;
		}
		
		System.out.println("Sum of Series: " + res);
		
	}
}

