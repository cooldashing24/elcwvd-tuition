// Chap7Ex5Demo44.java
class Chap7Ex5Demo44
{
	public static void main (String[] args)
	{
		int i = 5, n = 50;

		while (i <= n * n)
		{
			//System.out.println(i + ": " + Math.sqrt(i));	
	System.out.printf("SQRT of %d is %.3f", i, Math.sqrt(i));
			System.out.println();
			i++;
		}
	}
}