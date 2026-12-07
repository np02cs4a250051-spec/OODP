package Week1ws;
import java.util.Scanner;

public class ex8 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("enter first number:");
		int a = input.nextInt();
		System.out.print("enter second number:");
		int b = input.nextInt();
		
		System.out.println("Addition = " + (a+b));
		System.out.println("Subtraction = " + (a-b));
		System.out.println("Multiplication = " + (a*b));
		
		if(b!=0) {
			System.out.println("Divison = " + ((double) a/b));
		} else {
			System.out.println("Division is not possibleby 0");
		}
		input.close();
	}

}
