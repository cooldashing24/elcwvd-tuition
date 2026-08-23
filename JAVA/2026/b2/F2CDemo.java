// C = F * 1.8 + 32
// F2CDemo.java
class F2CDemo
{
	public static void main(String[] args)
	{
		double f = 132.6;
		double c = (f - 32) * 0.56;

		System.out.println("Fahrenheit: " + f);
		System.out.println("Celsius: " + c);
	}
}