// Chap7Ex4Demo.java
class Chap7Ex5Demo1
{
	public static void main (String [] args)
	{
		double rOI = 12;	// rate of interest
		double durM = 36;	// months
		double durY = durM / 12 ;	// years
		double pAmt = 10000, si = 0, net = 0, emi = 0;
		
		System.out.println("Duration(months): " + durM);
		System.out.println("Rate of Interest: " + rOI);
		
		while (pAmt <= 100000)
		{
			System.out.println("---------------------------------");
			System.out.println("Principal Amt: " + pAmt);

			si = (pAmt  * durY * rOI) / 100;
			System.out.println("Interest: " + si);
			
			net = si + pAmt;
			System.out.println("Net Payable: " + net);
			
			emi = net / durM;
			// System.out.println("EMI: " + emi);
			System.out.printf("EMI: %.2f \n", emi);
			
			pAmt += 10000; // pAmt = pAmt + 10000;
		}
	}
}





