package Week1ws;
import java.util.Scanner;


public class ex5 {
	public static void main(String[] args) {
		Scanner input= new Scanner(System.in);
		System.out.print("enter side lenthg:");
		double side = input.nextDouble();
		double area=side*side;
		
		System.out.println("Area of square=" +area);
		input.close();
	}

}
