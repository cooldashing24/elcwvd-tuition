class ShoppingByNiSeeDemo
{
	public static void main(String[] args)
	{
		double pAmt = 450800;
		double disc = 0, discPer = 0;
		
		System.out.println("Purchase Amount: " + pAmt);

		if (pAmt >= 150000)
		{
			discPer = 0.07;
		}
		else if (pAmt >= 75000)
		{
			discPer = 0.05;
		}
		else if (pAmt >= 25000)
		{
			discPer = 0.02;
		}
		
		disc = pAmt * discPer;
		System.out.println("Discount: " + disc);
		
		double netBill = pAmt - disc;
		System.out.println("Final Bill: " + netBill);
	}	
}









