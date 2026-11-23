// WAP to calculate sum of numbers between range

class SumOfSeriesUsingForLoopDemo2
{
	public static void main (String[] args)
	{
		// 1 + 2 + 3 + 4 + 5 => 15
		
		int start = 1, end = 5, res = 0;
		for (	; start <= end; start++)
		{
			System.out.println(start);
			res = res + start;
		}
		System.out.println("Sum: " + res);
	}
}