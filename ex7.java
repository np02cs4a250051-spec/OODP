package Week1ws;
import java.util.Scanner;

public class ex7 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("enter principal:");
		double principal = input.nextDouble();
		
		System.out.print("enter rate of interest:");
		double rate = input.nextDouble();
		
		System.out.print("enter time:");
		double time = input.nextDouble();
		
		double interest = (principal*rate*time)/100;
		
		System.out.println("Simple Interest = " + interest);
		
		input.close();		
	}

}
