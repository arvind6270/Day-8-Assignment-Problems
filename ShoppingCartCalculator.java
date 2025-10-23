package Day8;
import java.util.Scanner;
public class ShoppingCartCalculator {
	
	public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter total cart amount: ₹");
		        double amount = sc.nextDouble();
		        System.out.print("Is it festival season? (yes/no): ");
		        String festival = sc.next();
		        System.out.print("Do you have premium membership? (yes/no): ");
		        String premium = sc.next();
		        double discount = 0;
		        if (amount >= 10000)
		            discount = amount * 0.20;
		        else if (amount >= 5000)
		            discount = amount * 0.10;
		        if (festival.equalsIgnoreCase("yes"))
		            discount += (amount - discount) * 0.05;
		        double finalAmount = amount - discount;
		        if (premium.equalsIgnoreCase("yes"))
		            finalAmount -= 200;
		        System.out.println("Total Discount: ₹" + String.format("%.2f", discount));
		        System.out.println("Final Payable Amount: ₹" + String.format("%.2f", finalAmount));
		        sc.close();
		    


	}

}
