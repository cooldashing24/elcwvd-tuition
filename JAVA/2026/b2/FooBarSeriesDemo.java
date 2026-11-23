/*3 -> Foo
5 -> Bar
3 & 5 -> FooBar

// FooBarSeriesDemo.java

*/
class FooBarSeriesDemo
{
	public static void main (String[] args)
	{
		int i = 1, n = 20;
		
		while (i <= n)
		{
			System.out.print(i);
			if (i % 3 == 0 && i % 5 == 0)
			{
				System.out.print(" - FoooooBaaaar");
			}
			else if (i % 3 == 0)
			{
				System.out.print(" - Fooooo");
			}
			else if (i % 5 == 0)
			{
				System.out.print(" - Baaaar");
			}

			System.out.println();
			i++;
		}

	}
}