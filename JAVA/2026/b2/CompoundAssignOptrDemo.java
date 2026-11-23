// CompoundAssignOptrDemo.java
class CompoundAssignOptrDemo
{
	public static void main(String[] Jeele)
	{
		int candies = 10;
		System.out.println("#Candies: " + candies);
		
		// candies = candies + 25;
		candies += 35;
		System.out.println("#Candies+35: " + candies);
		
		candies -= 5;		// candies = candies - 5;
		System.out.println("#Candies - 5: " + candies);
		
		candies *= 2;		// candies = candies * 2;
		System.out.println("#Candies * 2: " + candies);
		
		candies /= 5;		// candies = candies / 5;
		System.out.println("#Candies / 5: " + candies);
		
		
		candies %= 3;		// candies = candies % 3;
		System.out.println("#Candies % 3: " + candies);
		
		
		
		
	}
}