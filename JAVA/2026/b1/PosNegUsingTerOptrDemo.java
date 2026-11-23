// PosNegUsingTerOptrDemo.java

class PosNegUsingTerOptrDemo
{
	public static void main(String[] args)
	{
		int n = -0;
		System.out.println("#: " + n);
		
		// variable = condition ? TRUE_PART : FALSE_PART
		
		System.out.println(n > 0 ? "+ve" : "-ve");
		
		String ans = n > 0 ? "positive" : "negative";
		System.out.println(n + " is a " + ans + " number");
	}
	
}