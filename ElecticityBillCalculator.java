package Day8;
import java.util.Scanner;


public class ElecticityBillCalculator {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Units Consumed:");
		int units=scanner.nextInt();
		System.out.println("Are you a senior citizen?(yes/no):");
		String senior=scanner.next();
		double bill=0;
		if(units<=100)
			bill=units*1.5;
		else if(units<=200)
			bill=(100*1.5)+(units-100)*2.0;
		else if(units<=300)
			bill=(100*1.5)+(100*2.0)+(units-200)*3.0;
		else
			bill=(100*1.5)+(100*2.0)+(100*3.0)+(units-300)*5.0;
		if(bill>1000)
			bill +=bill*0.10;
		if(senior.equalsIgnoreCase("yes"))
			bill -=bill*0.05;
		System.out.println("Total Electricity Bill:₹"+
			String.format("%.2f",bill));
		scanner.close();
		
		
		
		
		
		
		
		
	}

}
