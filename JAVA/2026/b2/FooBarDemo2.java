// FooBarDemo2.java
class FooBarDemo2
{
	public static void main (String[] args)
	{
		int i = 1, n = 20;
		while(i <= n) 
		{ 
			System.out.print(i);	
			
			// if(i % 3 == 0 && i % 5 == 0)
			if(i % 15 == 0)
			{
				System.out.print(" - FooBar");
			}
			else if (i % 3 == 0)
			{
				System.out.print(" - Foooo");
			}
			else if(i % 5 == 0)
			{
				System.out.print(" - Bar");
			}

			System.out.println();		
			i = i +1;
		}		
	}
	
}