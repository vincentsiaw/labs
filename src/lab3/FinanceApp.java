package lab3;

import java.util.Scanner;
import java.text.DecimalFormat;

public class FinanceApp {
	public static void main (String [] args) {
		Scanner scan = new Scanner (System.in);
		DecimalFormat df = new DecimalFormat ("#.##");
		
		System.out.println("Enter the subtotal and a gratuity rate: ");
		double subtotal = scan.nextDouble();
		double gratuityRate = scan.nextDouble();
		
		double gratuity = subtotal*(gratuityRate)/100;
		double total = subtotal + gratuity;
		
		
		System.out.print("The gratuity is $" + df.format(gratuity) 
				+ " and total is $" + df.format(total));
		
		
	}
}
