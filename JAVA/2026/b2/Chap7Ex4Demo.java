// Chap7Ex4Demo.java
class Chap7Ex4Demo
{
	public static void main (String [] args)
	{
		double si, sum, emi, durM;
		double rOI = 12; // rate of interest per annum
		durM = 36;	// months
		double loanAmt = 10000, end = 100000;
		double durY = durM / 12;
		
		while (loanAmt <= end)
		{
			System.out.println("--------------------");
			System.out.println("Loan Amt: " + loanAmt);
			
			si = (loanAmt * rOI * durY) / 100;
			System.out.println("Simple Interest: " + si);
			
			sum = loanAmt + si;
			System.out.println("Net Payable Amt: " + sum);
			
			emi = sum / durM;
			System.out.println("EMI: " + emi);
			
			// EMI for 10000 is 377.77 at 12% interest for 36 months with total interest 3600, net payable is 13600
			// System.out.println(loanAmt + " loan: EMI " + emi + " for 36 months at 12%; total payable INR " + sum + " (INR" + si + " interest).");
			
			loanAmt += 10000; // loanAmt = loanAmt + 10000;
		}
	}
}