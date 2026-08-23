// AreaOfTriangleDemo.java
class AreaOfTriangleDemo
{
	public static void main(String[] args)
	{
		double base = 25.73, height = 18.55;
		System.out.println("Paayo: " + base);
		System.out.println("Vedh: " + height);
		
		double area = 0.5 * base * height;
		System.out.println("Area of Triangle: " + area);
		
		System.out.printf("Area: %.2f", area);
		System.out.println();
	}
}