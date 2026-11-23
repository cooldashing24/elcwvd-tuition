// XFibonacciNumbersDemo.java
class XFibonacciNumbersDemo
{
	public static void main (String[] args)
	{
		int a = 0, b = 1, c, i = 1, n = 10;
		while (i <= n)
		{
			// System.out.println("I: " + i + "  --- A: " + a);
			System.out.println(a);
			c = a + b;
			a = b;
			b = c;
			i++;
		}
		// System.out.println("Total #'s: " + i);
	}
}



