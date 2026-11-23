// LargerOf2NosDemo.java
class LargerOf2NosDemo
{
	public static void main(String[]args)
	{
		int a = 30, b = 30;
		System.out.println("Value of A: " + a);
		System.out.println("Value of B: " + b);
		System.out.println("Condition: " + (a > b));

		if (a > b)
		{
			System.out.println("A is larger than B");
			System.out.println(a + " is larger than " + b);
		}
		else
		{
			System.out.println("B is larger than A");
			System.out.println(b + " is larger than " + a);
		}
	
	}
}