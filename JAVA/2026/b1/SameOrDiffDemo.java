// SameOrDiffDemo.java
class SameOrDiffDemo
{
	public static void main(String[]args)
	{
		double a = -6, b = 0.25;
		System.out.println("Value of A: " + a);
		System.out.println("Value of B: " + b);
		System.out.println("Cond: " + (b == a));
		
		if (a == b)
		{
			System.out.println("Same");
		}
		else
		{
			System.out.println("Diff");
		}
		
	}
}