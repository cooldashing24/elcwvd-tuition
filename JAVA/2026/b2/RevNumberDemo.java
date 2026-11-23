//class PalindromeDemo
//class ArmstrongDemo
// class SumOfDigitsDemo
class RevNumberDemo
{
	public static void main(String[] args)
	{
		int ogNo = 1331, rev = 0;
		int n = ogNo, rem = 0, sum = 0;
		
		System.out.println("Original #: " + ogNo);

		while (n > 0)
		{
			rem = n % 10;		// extract last digit
			rev = rev * 10 + rem;	// reverse logic
			n = n / 10;	// remove last digit
			
			sum = sum + (rem * rem * rem);
		}
		
		//System.out.println("Reverse #: " + rev);
		System.out.println("Sum of all digits: " + sum);
 
		System.out.println(rev == ogNo ? "Armstrong" : "Not an Armstrong");
	}
}
