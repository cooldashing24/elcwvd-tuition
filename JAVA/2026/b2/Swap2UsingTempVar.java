// Swapping of 2 Variables Using Temp Variable
// Swap2UsingTempVar.java
class Swap2UsingTempVar
{
	public static void main(String[] args)
	{
		double x = 9.2, y = 3.6, temp;

		System.out.println("------- Be4 Swapping -------");
		System.out.println("Value of X: " + x);
		System.out.println("Value of Y: " + y);
		
		// Swapping
		temp = x;
		x = y;
		y = temp;
		
		
		System.out.println("------- After Swapping -------");
		System.out.println("Value of X: " + x);
		System.out.println("Value of Y: " + y);
	}
}