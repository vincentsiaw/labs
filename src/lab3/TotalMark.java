package lab3;
import java.util.Scanner;
import java.text.DecimalFormat;

public class TotalMark {
	public static void main (String [] args) {
		Scanner scan = new Scanner (System.in);
		DecimalFormat df = new DecimalFormat ("#.##");
		
		System.out.print("Enter matric number: ");
		int matric = scan.nextInt();
		
		System.out.print("Enter mark for Assessment1: ");
		double asmt1 = scan.nextDouble();
		
		System.out.print("Enter mark for Assessment2: ");
		double asmt2 = scan.nextDouble();
		
		System.out.print("Enter mark for Lab Assignment: ");
		double lab = scan.nextDouble();
		
		System.out.print("Enter your final Exam mark: ");
		double exam = scan.nextDouble();
		
		
		double finalMark = (asmt1*.15) + (asmt2*.20) + (lab*.35) + (exam*.30);
		
		System.out.println("");
		System.out.println("Your total mark for CSC3100 "
				+ "("
				+ df.format(asmt1*.15) + "+" 
				+ df.format(asmt2*.20) + "+" 
				+ df.format(lab*.35) + "+" 
				+ df.format(exam*.30)
				+ ")" + " is " + df.format(finalMark)
				);
	}
}


