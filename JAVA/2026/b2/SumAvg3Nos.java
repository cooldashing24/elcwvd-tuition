// SumAvg3Nos.java
class SumAvg3Nos
{
	public static void main(String[] arhs)
	{
		double x = 13, y = 7, z = 8, sum;
		
		System.out.println("Value of X: " + x);
		System.out.println("Value of Y: " + y);
		System.out.println("Value of Z: " + z);
		
		sum = x + y + z;
		System.out.println("Total: " + sum);
		
		double avg = sum / 3;
		System.out.println("Average: " + avg);
	}
}