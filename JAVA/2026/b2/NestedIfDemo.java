// NestedIfDemo
// Larger of 3 Nos
class NestedIfDemo
{
	public static void main(String[] args)
	{
		int x = 300, y = 800, z = 3000;
		System.out.println("X: " + x);
		System.out.println("Y: " + y);
		System.out.println("Z: " + z);
		
		if (x > y)
		{
			System.out.println("X");
			if (x > z)
			{
				System.out.println("X is largest");
			}
			else
			{
				System.out.println("Z is largest");
			}
		}
		else
		{
			if (y > z)
			{
				System.out.println("Y is largest");
			}
			else
			{
				System.out.println("Z is largest");
			}
		}
		
	}
}







