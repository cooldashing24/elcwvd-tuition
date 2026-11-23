// ForLoopDemo2.java
// WAP to print odd numbers between range

class ForLoopDemo2
{
	public static void main (String[] args)
	{
		int end = 20, start = 4;
		// int i = start % 2 == 0 ? start + 1 : start;
		int i = start;
		System.out.println("I b4 Change: " + i);
		if (i % 2 == 0)
		{
			i++;
		}
		System.out.println("I After Change: " + i);
		
		for (	; i <= end; i += 2)
		{
			System.out.println(i);
		}
	}
}