class ArithmeticOptrDemo
{
	public static void main(String[] neesee)
	{
		// dataType variableName = value;
		int x = 70, y = 8;

		System.out.println("Value of X: " + x);
		System.out.println("Value of Y: " + y);
		
		
		int sum = x + y;
		System.out.println("Addition: " + sum);
		
		System.out.println("Concatenate: " + x + y);
		System.out.println("Sum: " + (x + y));
		
		System.out.println("Subtraction: " + (x - y));
		System.out.println("Multiplication: " + (x * y));
		System.out.println("Division: " + (x / y));
		System.out.println("Remainder: " + (x % y));
		
		
		// Floating Type
		System.out.println("----------- Floating Type -----------");
		double a = 70, b = 8;

		System.out.println("Value of A: " + a);
		System.out.println("Value of B: " + b);
		
		System.out.println("Concatenate: " + a + b);
		
		double add = a + b;
		System.out.println("Addition: " + add);
		
		System.out.println("Subtraction: " + (a - b));
		System.out.println("Multiplication: " + (a * b));
		System.out.println("Division: " + (a / b));
		System.out.println("Remainder: " + (a % b));
	}
}