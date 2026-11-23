// 1 * 2 * 3 * 4 * 5 = 120
// FactorialUsingWhileLoopDemo1.java
class FactorialUsingWhileLoopDemo1
{
	public static void main (String [] args)
	{
		double start = 1, end = 5;
		double res = 1;
		
		while (start <= end)
		{
			// System.out.println(res + " : " + start);
			res *= start;	// res = res * start;
			++start;	//start = start + 1; or start += 1; or start++;
		}
		
		System.out.println("Factorial of " + end + " is " + res);
		
	}
}

