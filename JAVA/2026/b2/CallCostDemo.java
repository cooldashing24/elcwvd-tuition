class CallCostDemo
{
	public static void main(String[] args)
	{
		int durSec = 40;	// seconds
		double costSec = 2, balPaise = 500.55;
		System.out.println("Old Balance(Paise) : " + balPaise);
		System.out.println("Call Durations(Sec) : " + durSec);
		System.out.println("Charges Per Second : " + costSec);
		
		double callCharge = durSec * costSec;
		System.out.println("Call Charges: " + callCharge);
		
		balPaise = balPaise - callCharge;
		System.out.println("New Balance(Paise): " + balPaise);
	}
}