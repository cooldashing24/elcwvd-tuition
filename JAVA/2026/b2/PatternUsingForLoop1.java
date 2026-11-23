class PatternUsingForLoop1
{
	public static void main(String[] args)
	{
		int n = 5, dia = 1;
		for (int row = n; row >= 1; row--)
		{
			for (int col = row; col >= 1; col--)
			{	
				System.out.print("\t *");
			}
			System.out.println();
		}
		
		
		
	}
}