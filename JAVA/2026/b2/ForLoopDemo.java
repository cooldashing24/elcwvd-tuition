/*
	[] -> means optional
	Syntax:
	
	for ([initialization]; [condition]; [updt Stmt])
	{
		// body code
	}
*/


// OddSeriesUsingForLoopDemo.java
// class ForLoopDemo
class OddSeriesUsingForLoopDemo
{
	public static void main (String[] args)
	{
		int end = 50, start = 12;
		System.out.println("Start: " + start);
		// int i = start % 2 == 0 ? start + 1 : start;

		int i = start;
		if (start % 2 == 0)
		{
			i = start + 1;
		}

		System.out.println("I: " + i);
		
		for (; i <= end; i += 2)
		{
			System.out.println(i);
		}
	}
}











