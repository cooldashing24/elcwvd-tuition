// SimpleInterestDemo2.java
class SimpleInterestDemo2
{
	public static void main(String[] arhs)
	{
		double principalAmt = 500000, rate = 8.5;
		byte time = 17;
		
		double interest = (principalAmt * rate * time) / 100;
		
	System.out.println("Principal Amount: " + principalAmt);
	System.out.println("Rate of Interest: " + rate);
	System.out.println("Period: " + time + " years");
	System.out.println("Interest: " + interest);
		
		double matAmt = principalAmt + interest;
	System.out.println("Maturity Amt: " + matAmt);
	}
}