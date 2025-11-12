package lab3;
import java.util.Scanner;
import java.text.DecimalFormat;

public class receiptGenerator {
	public static void main (String [] args) {
		Scanner scan = new Scanner (System.in);
		DecimalFormat df = new DecimalFormat ("#.##");
		 
		//User-Define Item 1
		System.out.print("Item 1: ");
		String name1 = scan.next();
		
		System.out.print("Quantity: ");
		int quantity1 = scan.nextInt();
		
		System.out.print("Unit Price: RM");
		double price1 = scan.nextDouble();
		
		//User-Define Item 2
		System.out.print("Item 2: ");
		String name2 = scan.next();
		
		System.out.print("Quantity: ");
		int quantity2 = scan.nextInt();
		
		System.out.print("Unit Price: RM");
		double price2 = scan.nextDouble();
		
		
		//Calculation
		double amount1 = quantity1 * price1;
		double amount2 = quantity2 * price2;
		double subtotal = amount1 + amount2;
		double tax = subtotal*.06;
		double servcharge = subtotal*.10;
		double total = subtotal + servcharge + tax;
		
		//Print
		System.out.println("");
		
		System.out.println("Item 1: " + name1);
		System.out.println("Quantity: " + quantity1);
		System.out.println("Unit Price: RM" + df.format(price1));
		System.out.println("Amount: RM" + df.format(amount1));
		
		System.out.println("*****************************");
		
		System.out.println("Item 2: " + name2);
		System.out.println("Quantity: " + quantity2);
		System.out.println("Unit Price: RM" + df.format(price2));
		System.out.println("Amount: RM" + df.format(amount2));
		
		System.out.println("");
		
		System.out.println("Subtotal: RM" + df.format(subtotal));
		System.out.println("Government Tax: RM" + df.format(tax));
		System.out.println("Service Charge: RM" + df.format(servcharge));
		
		System.out.println("");
		
		System.out.println("Total: RM" + df.format(total));
		
	}
		
}
