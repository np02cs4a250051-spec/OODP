package Week1ws;
import java.util.Scanner;

public class ex10 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("enter quantity:");
		int quantity = input.nextInt();
		System.out.print("enter price per item:");
		double price = input.nextDouble();
		
		double totalCost = quantity*price;
		
		System.out.println("total cost: " + totalCost);
		input.close();
	}

}
