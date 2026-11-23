// EvenSeries
class WhileLoopDemo2
{
	public static void main(String[] args)
	{
		int start = -1, end = 10;
		int rem = start % 2;
		System.out.println("REMAINDER: " + rem);
		System.out.println("START: " + start);
		if (rem != 0)
		{
			start = start + 1;
		}
		System.out.println("START: " + start);
		
		while (start <= end)
		{
			System.out.println(start);
			start = start + 2;
		}
	}
}