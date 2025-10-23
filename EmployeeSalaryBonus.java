package Day8;
import java.util.Scanner;

public class EmployeeSalaryBonus {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		int experience=scanner.nextInt();
		System.out.print("Enter performance score (out of 10): ");
        int performance = scanner.nextInt();

        double salary = 0;

        
        if (experience < 2) {
            salary = 30000;
            System.out.println("Level: Junior");
        } else if (experience >= 2 && experience <= 5) {
            salary = 50000;
            System.out.println("Level: Mid-level");
        } else if (experience > 5) {
            salary = 70000;
            System.out.println("Level: Senior");
        }

        
        if (performance >= 8) {
            double bonus = 0.10 * salary;
            salary += bonus;
            System.out.println("Bonus applied: ₹" + bonus);
        } else {
            System.out.println("No bonus applied.");
        }

        
        System.out.println("Final Salary: ₹" + salary);

        scanner.close();
    


	}

}
