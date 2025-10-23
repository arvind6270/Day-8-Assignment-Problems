package Day8;

import java.util.Scanner;

public class ParkingFeeCalculator {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter vehicle Type(Car,Bike,Truck):");
		String type=scanner.next().toLowerCase();
		System.out.print("Enter  amount: ₹");
        double amount = scanner.nextDouble();
		System.out.println("Enter the Arrival Time (24 hrs format):");
		int ArrivalTime=scanner.nextInt();
		System.out.println("Enter the Departure Time(24 hrs format):");
		int DepartureTime=scanner.nextInt();
		double rate=0;
		if (type.equals("Car")) {
			rate=50;
		}else if (type.equals("Bike")) {
			rate=30;
		}else if (type.equals("Truck")){
		rate=100;
	    }else {
	    	
		System.out.println("Invalid type!");
		scanner.close();
		return;
	}
		int hours;
		if(DepartureTime>=ArrivalTime) {
			hours=DepartureTime-ArrivalTime;
		}else {
			hours=(24-ArrivalTime)+DepartureTime;
		}
		double totalFee=rate*hours;
		if(hours>5) {
			totalFee=totalFee-(totalFee*0.2);		
		}
		boolean surcharge = false;
        if ((ArrivalTime < 8 && DepartureTime <= 8) || (ArrivalTime >= 18 && DepartureTime > ArrivalTime)) {
            surcharge = true;
        } else if (ArrivalTime < 8 && DepartureTime > 8) {
            surcharge = true;
        } else if (ArrivalTime >= 18 && DepartureTime < 8) {
            surcharge = true;
        }

        if (surcharge) {
            totalFee = totalFee + (totalFee * 0.5);
        }
        System.out.println("Total parking fee: ₹" + totalFee);

        scanner.close();
		
		
	}
}
