package Week1ws;
import java.util.Scanner;

public class ex9 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("enter radius:");
		double radius = input.nextDouble();
		
		double area=Math.PI*radius*radius;
		
		System.out.println("Area of circle is " + area);
		input.close();
	}

}
