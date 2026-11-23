// OddEvenDemo.java
class OddEvenDemo
{
	public static void main(String[]args)
	{
		int x = 13;
		System.out.println("Value of X: " + x);
		
		int rem = x % 2;
		System.out.println("Remainder: " + rem);
		
		if (rem == 0)
		{
			System.out.println("Even");
		}
		else
		{
			System.out.println("Odde");
		}
	
	}
}