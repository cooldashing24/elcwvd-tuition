import java.util.Arrays;

class ArrayFillAndSortDemo
{
	// methods or functions
	public static void main(String[] args)
	{
		// Collection of elements of same data type
		// DataType[] arrayName  or DataType arrayName[]
		
		double list[] = {5.7, 6.66, 7.72, 8.11, 1.99, 0.33, -4.5, 5.7, 6.66, 7.72, 8.11, 1.9};
		//System.out.println(list);
		
		display(list);
		
		System.out.println("-------------- Partial Sorting --------------");
		
		// SORT -> partial, complete
		// Syntax: Arrays.sort(list, startIndex, endIndex);
		// startIndex -> inclusive
		// endIndex -> exclusive
		Arrays.sort(list, 3, 9);
		
		display(list);

		System.out.println("-------------- Complete Sorting --------------");

		// Syntax: Arrays.sort(list);
		Arrays.sort(list);
		
		display(list);
		
		System.out.println("-------------- Partial Fill --------------");
		// FILL -> partial, complete
		// Syntax: Arrays.fill(list, startIndex, endIndex, value);
		// startIndex -> inclusive, endIndex -> exclusive
		Arrays.fill(list, 3, 6, 0.5);
		
		display(list);
		
		System.out.println("-------------- Complete Fill --------------");
		// Syntax: Arrays.fill(list, value);

		Arrays.fill(list, 24);
		
		display(list);
		
	}
	
	static void display(double x[])
	{
		int nEle = x.length;
		System.out.println("Total Elements: " + nEle);
		
		for (int i = 0; i < nEle; i++)
		{
			System.out.println("X[" + i + "]: " + x[i]);
		}
	}
}