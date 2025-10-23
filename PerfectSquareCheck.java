package Day8;
import java.util.Scanner;

public class PerfectSquareCheck {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a number: ");
	        int n = sc.nextInt();

	        if (n >= 0) {
	            int root = (int)Math.sqrt(n);
	            if (root * root == n) {
	                System.out.println("Perfect Square");
	            } else {
	                System.out.println("Not Perfect Square");
	            }
	        } else {
	            System.out.println("Not Perfect Square");
	        }

	        sc.close();
	    }
	}



