/* 10% Discount on every bill amonut

S1: Start
S2: Declare variables: billAmt, disc, netBill
S3: Get value for billAmt
S4: disc = billAmt * 0.1
S5: netBill = billAmt - disc;
S6: Display netBill, billAmt, disc;
S7: Stop

*/

// Chap7Ex1Demo2.java
class Chap7Ex1Demo2
{
	public static void main(String[] arhs)
	{
		double billAmt = 80000, disc, netBill;
		
		disc = billAmt * 0.1;
		netBill = billAmt - disc;
		
		System.out.println("Bill Amount: " + billAmt);
		System.out.println("Discount: " + disc);
		System.out.println("Net Bill: " + netBill);
	}
}














