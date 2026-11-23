// FactorialUsingForLoopDemo.java
// class SeriesUsingForLoopDemo
class FactorialUsingForLoopDemo
{
	public static void main (String[] args)
	{
		// 1 * 2 * 3 * 4 * 5
		int end = 1, res = 1;
		
		for (int start = 5; start >= end; start--)
		{
			//System.out.println(start);
			res = res * start;
		}
		
		
		System.out.println("Factorial: " + res);
	}
}

