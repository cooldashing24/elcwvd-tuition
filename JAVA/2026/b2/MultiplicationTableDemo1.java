// MultiplicationTableDemo1.java
class MultiplicationTableDemo1
{
	public static void main(String[] args)
	{
		double mul = 5;
		int i = 1; // i means start
		int n = 10; // n means end

		while (i <= n)
		{
			System.out.println(mul + " x " + i + " = " + (mul * i));
			i++;
		}
		
	}
}