package Day8;
import java.util.Scanner;
public class QuadrilateralType {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter four sides (a b c d): ");
	        int a = sc.nextInt();
	        int b = sc.nextInt();
	        int c = sc.nextInt();
	        int d = sc.nextInt();

	        if (a == b) {
	            if (b == c && c == d) {
	                System.out.println("Square");
	            } else {
	                System.out.println("Other");
	            }
	        } else {
	            if (a == c && b == d) {
	                System.out.println("Rectangle");
	            } else {
	                System.out.println("Other");
	            }
	        }

	        sc.close();
	    }
	}



