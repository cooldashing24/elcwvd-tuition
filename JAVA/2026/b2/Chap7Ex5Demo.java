
// Chap7Ex5Demo.java
class Chap7Ex5Demo
{
	public static void main (String [] args)
	{
		System.out.println(Math.sqrt(25));
		double start = Math.sqrt(25), end = 50;
		double i = Math.sqrt(25);
		
		while (i <= end)
		{
			System.out.println(start + " : " + Math.sqrt(start));
			start = Math.sqrt(start );
			i++;
		}
	}
}