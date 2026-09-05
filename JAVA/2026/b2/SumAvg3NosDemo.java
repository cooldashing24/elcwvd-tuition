/*
currentAge = 17
expectedAge = 90

remDays
remWeeks
remMonths
remYears
*/



// SumAvg3NosDemo.java
class SumAvg3NosDemo
{
	public static void main(String[] Jeele)
	{
		int cA = 17, expAge = 90;
		
		System.out.println("Haal ni ummar: " + cA);
		System.out.println("Dharo ke (ummar): " + expAge);
		
		int remY = expAge - cA;
		System.out.println("Baki na varso: " + remY);
		
		int remM = remY * 12;
		System.out.println("Baki na mahina'o: " + remM);
		
		int remD = remY * 365;
		System.out.println("Baki na divas'o: " + remD);
		
		int remW = remY * 52;
		System.out.println("Baki na athvadiya'o: " + remW);
		
		
		
		
		
	}
}