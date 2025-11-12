package lab4;

import java.util.Scanner;

public class TuitionFeeCalc {
	public static void main (String [] args) {
		Scanner scan = new Scanner (System.in);
		
		//print header/title
		System.out.println("");
		System.out.println("************************************************");
		System.out.println("");
		System.out.println("	       Tuiton Fee Calculator	         ");
		System.out.println("");
		System.out.println("");
		
		//inputs
		
		System.out.print("    Program Code: ");
		String code = scan.nextLine();
		
		System.out.print("    Semester No.: ");
		int sem = scan.nextInt();
		
		System.out.print("    Credit Hours Registered: ");
		int credits = scan.nextInt();
		
		String programName = "null";
		double semFee = 1;
		double creditFee = 1;
		
		
		if (code.equals("MCS")) {
			if (sem == 1) {
				semFee = 1250;
			}
			else if (sem == 2){
				semFee = 1000;
			}
			creditFee = 250;
			programName = "Master of Computer Science";
		}
		else if (code.equals("ME")) {
			if (sem == 1) {
				semFee = 1400;
			}
			else if (sem == 2) {
				semFee = 1100;
			}
			creditFee = 250;
			programName = "Master of Environment";
		}
		else if  (code.equals("MPM")) {
			if (sem == 1) {
				semFee = 1250;
			}
			else if (sem == 2) {
				semFee = 1000;
			}
			creditFee = 275;
			programName = "Master in Plantation Management";
		}
		else if (code.equals("MEOH")) {
			if (sem == 1) {
				semFee = 1250;
			}
			else if (sem == 2) {
				semFee = 1000;
			}
			creditFee = 350;
			programName = "Master of Environment and Occupational Health";	
		}
		
		
		double TotalTuitionFee = semFee + (creditFee * credits);
		
		
		//print output
		System.out.println("----------------------------");
		System.out.println("    Program Name: " + programName);
		System.out.println("    Semester No.: " + sem);
		System.out.println("    Credit Hours: " + credits);
		System.out.println("    Total Tuition Fee: RM" + TotalTuitionFee);
		System.out.println("");
		System.out.println("");
		System.out.println("************************************************");
	}
}
