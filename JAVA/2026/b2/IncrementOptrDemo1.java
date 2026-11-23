// IncrementOptrDemo1.java
class IncrementOptrDemo1
{
	public static void main(String args[])
	{
		int x = 7;
		System.out.println("Value of X: " + x);

		x++;	// x = x + 1
		System.out.println("Post Incr(increase by 1): " + x);
		
		++x;	// x = x + 1
		System.out.println("Pre Incr(increase by 1): " + x);
		
		System.out.println(x++);
		System.out.println("Value of X: " + x);
		
		System.out.println(++x);
		System.out.println("Value of X: " + x);
	}
	
}