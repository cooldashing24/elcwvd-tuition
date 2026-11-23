// NegPosUsingTernaryOptrDemo.java
class NegPosUsingTernaryOptrDemo
{
	public static void main(String args[])
	{
		int a = 9;
		
		System.out.println("Value of A: " + a);
		
		// condition ? TRUE_PART : FALSE_PART
		
		System.out.println(
			a > 0 ? "Positive" : "Negative"
		);
		
		String res = a > 0 ? "+ve" : "-ve";
		System.out.println(a + " is a " + res + " #");

	}
}

