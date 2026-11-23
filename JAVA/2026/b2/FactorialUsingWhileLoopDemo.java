// FactorialUsingWhileLoopDemo.java
class FactorialUsingWhileLoopDemo
{
	public static void main (String [] args)
	{
		double start=1, end=5, res = 1;
		
		while(start <= end)
		{
			//System.out.println(start);
			res = res * start;	// to calc product with numb
			start = start + 1;	// start++
		}
		
System.out.println("Factorial of " + end  + ": " + res);
	}
}