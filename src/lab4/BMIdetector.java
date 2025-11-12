package lab4;
import java.util.Scanner;

public class BMIdetector {
	public static void main (String [] args) {
		Scanner scan = new Scanner (System.in);
		
		double bmi = -1;
		double waistSize = -1;
		String gender = "null";
		
		System.out.print("Press Enter To Start");
		scan.nextLine();
		
		System.out.print("Enter gender (Men or Women): ");
		gender = scan.nextLine();
		
		while (bmi < 0) {
			if (bmi < 0) {
				System.out.print("Enter BMI: ");
				bmi = scan.nextDouble();
				
				if (bmi < 0) {
					System.out.println("Only positive value is accepted");
				}
			}
		}
		
		while (waistSize < 0) {
			if (waistSize < 0) {
				System.out.print("Enter waist size: ");
				waistSize = scan.nextDouble();
				
				if (waistSize < 0) {
					System.out.println("Only positive value is accepted");
				}
			}
		}

		String bmiId = "null";
		String healthId = "null";
		
		//weight category selection
		if (bmi >= 35) {
			bmiId = "SEVERELY OBESE";
		}
		else if (bmi >= 30) {
			bmiId = "OBESE";
		}
		else if (bmi >= 25) {
			bmiId = "OVERWEIGHT";
		}
		else if (bmi >= 18) {
			bmiId = "NORMAL";
		}
		else if (bmi >= 0) {
			bmiId = "UNDERWEIGHT";
		}
		
		
		//health risk category selection
		if (gender.equals("Men")) {
			if (waistSize > 40) {
				healthId = "HIGHER RISK";
			}
			else {
				healthId = "LOWER RISK";
			}
		}
		else if (gender.equals("Women")) {
			if (waistSize > 35) {
				healthId = "HIGHER RISK";
			}
			else {
				healthId = "LOWER RISK";
			}
		}
		else {
			gender = "null";
			healthId = "null";
		}
		
		//print output
		System.out.println("");
		System.out.println("**********************************************");
		System.out.println("");
		System.out.println("	       HEALTH INDICATOR	             ");
		System.out.println("");
		System.out.println("");
		System.out.println("    Gender: " + gender + "			     ");
		System.out.println("    BMI: " + bmi + "				     ");
		System.out.println("    Waist Size: " + waistSize + "		             ");
		System.out.println("");
		System.out.println("");
		System.out.println("             *****  " + bmiId + "  *****             ");
		System.out.println("");
		System.out.println("");
		System.out.println("                 " + healthId + "	             ");
		System.out.println("     for Heart Disease and Type 2 Biabetes   ");
		System.out.println("");
		System.out.println("");
		System.out.println("**********************************************");		
		
	}
}
