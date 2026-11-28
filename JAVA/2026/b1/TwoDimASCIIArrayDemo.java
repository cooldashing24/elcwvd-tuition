// array[ROW][COL]

class TwoDimASCIIArrayDemo
{
	public static void main(String[] args)
	{
		int names[][] = {
			{'J', 'A', 'V', 'A'},		// 0 row
			{'C'},				// 1 row
			{'C', '+', '+'},			// 2 row
			{'P', 'y', 't', 'h', 'o', 'n'},	// 3 row
			{'B', 'a', 's', 'i', 'c'},		// 4 row
		};
		
		int rows = names.length;
		for (int i = 0; i < rows; i++)
		{
			int cols = names[i].length;
			for (int j = 0; j < cols; j++)
			{
				System.out.print(names[i][j] + " ");
			}
			
			System.out.println();
		}
	}
}









