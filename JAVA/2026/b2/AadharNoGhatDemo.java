class AadharNoGhatDemo
{
	public static void main(String[] args)
	{
		double base = 2, power = 5;
 
		System.out.println("Aadhar: " + base);
		System.out.println("Ghat: " + power);
		
		double res = 1;
		for (int i = 1; i <= power; ++i)
		{
			res = res * base;
		}
		
		System.out.println("Jawab: " + res);
	}
}








