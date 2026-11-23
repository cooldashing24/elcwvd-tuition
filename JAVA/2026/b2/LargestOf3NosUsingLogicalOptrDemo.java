 // LargestOf3NosUsingLogicalOptrDemo.java
class LargestOf3NosUsingLogicalOptrDemo
{
	public static void main(String[] args)
	{
		int x = 300, y = 800, z = 3000;
		System.out.println("X: " + x);
		System.out.println("Y: " + y);
		System.out.println("Z: " + z);
		
		if (x > y && x > z)
		{
			System.out.println("X is largest");
		}
		else if (y > z)
		{
			System.out.println("Y is largest");
		}
		else
		{
			System.out.println("Z is largest");
		}
	}
}







