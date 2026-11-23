// IncrementOptrDemo.java
class IncrementOptrDemo
{
	public static void main(String args[])
	{
		int x = 7;
		System.out.println("Value of X: " + x);
		
		x++;	// x = x + 1
		x++;	// x = x + 1
		x++;	// x = x + 1
		x++;	// x = x + 1
		x++;	// x = x + 1
		x++;	// x = x + 1
		x++;	// x = x + 1
		
		x += 10;
		System.out.println("Post Incr X by 1: " + x);
		
		++x;	// x = x + 1
		System.out.println("Pre Incr X by 1: " + x);
		
		System.out.println("++x: " + (++x));	// 10
		
		System.out.println("x++: " + (x++));
		System.out.println("Value of X: " + x);
	}
}
