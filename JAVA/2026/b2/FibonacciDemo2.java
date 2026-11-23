/*
Fibonacci
*/

class FibonacciDemo2
{
	public static void main (String[] args)
	{
		int a = 0, b = 1, c, i = 1, n = 20;
		
		while (i <= n)
		{
			System.out.println(a);
			c = a + b;
			a = b;
			b = c;
			i++;
		}
		
		System.out.println("Total #'s: " + (i - 1));
		System.out.println("I: " + i);
	}
}