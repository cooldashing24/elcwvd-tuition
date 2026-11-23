// Chap7Ex2Demo.java

/* WAP to calculate and display bill with discount 
if purchase amount is greater than 5000 the 10 % discount
else no discount
*/

class Chap7Ex2Demo
{
	public static void main(String[]args)
	{
		double discPer = 0.1;
		double billAmt = 5000.0007, disc = 0;
		
		if (billAmt >= 5000)
		{
			disc = billAmt * discPer;
		}		
		
		System.out.println("Bill Amount: " + billAmt);
		System.out.println("Discount: " + disc);
		
		double netBill = billAmt - disc;
		System.out.println("Net Bill: " + netBill);
	}
}



