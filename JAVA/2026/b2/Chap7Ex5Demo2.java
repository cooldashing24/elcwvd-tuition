// Chap7Ex5Demo1.java
class Chap7Ex5Demo2
{
	public static void main (String [] args)
	{
		int start = 5, end = 50;
		double sqrt = Math.sqrt(start);
		
		while (sqrt <= end)
		{
			System.out.printf("SQRT of %d is %.2f", start , sqrt);
			System.out.println();
			start++;
			sqrt = Math.sqrt(start);
		}
	}

}