// MultiplicationTableDemo.java
class MultiplicationTableDemo
{
	public static void main (String [] args)
	{
		double a = 5.5;	// table for
		int i = 1, n = 10;	// i means start, n means end
		while (i <= n)
		{
			System.out.println(a + " x " + i + " = " + (a * i));
			i++;
		}
	}
}