// DecrementOptrDemo.java
class DecrementOptrDemo
{
	public static void main(String args[])
	{
		int x = 7;
		System.out.println("Value of X: " + x);
		
		x--;	// x = x - 1
		System.out.println("Post Decr X by 1: " + x);
		
		--x;	// x = x - 1
		System.out.println("Pre Decr X by 1: " + x);
		
		System.out.println("--X: " + (--x));

		System.out.println("x--: " + (x--));
		System.out.println("Value of X: " + x);
	}
}
