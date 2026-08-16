// VariableDemo.java
class VariableDemo
{
	public static void main(String[] args)
	{
		// Declaration
		// DataType variableName;
		// camelCase
		
		byte age;	// declaration
		age = 12;		// initialization
		System.out.println("Age: " + age);
		
		age = 13;
		System.out.println("New age: " + age);
		
		// DataType variableName = value;
		int totalBooks = 5568;	// int is default for integers
		System.out.println("Total # Books: " + totalBooks);
		
		long totAnts = 4531245445646L;
		System.out.println("Total # Ants: " + totAnts);
		
		float weightPen = 45.77F;
		System.out.println("Pen Weight: " + weightPen);
		
		double price = 55784.454;	// double is default for floating type
		System.out.println("Cost: " + price);
		
		
		char symbolUSD = ' ';
		System.out.println("USD: " + symbolUSD);
	
		boolean canVote = false;
		System.out.println("Can you vote?: " + canVote );
		
	}
}