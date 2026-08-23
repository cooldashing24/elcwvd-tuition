// SimpleInterestDemo.java
class SimpleInterestDemo
{
	public static void main(String[] args)
	{
		double pAmount = 180000, rate = 12.5;
		byte time = 20;


		System.out.println("Rate of Interest: " + rate);
		System.out.println("Period: " + time);
		
		double interest = (pAmount * rate * time) / 100;
		System.out.println("Maturity Interest: " + interest);

		
		
	}
}