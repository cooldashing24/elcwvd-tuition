class  Ex1Chap7Demo
{
	public static void main (String[] args)
	{
		double billAmt = 7700;
		
		// 10% discount
		double disc = billAmt * 0.1;
		
		System.out.println("Bill Amount: " + billAmt);
		System.out.println("Discount 10%: " + disc);
		
		
		double paymentAmt = billAmt - disc;
		System.out.println("Payment Amount: " + paymentAmt );
		
		
		}
	}