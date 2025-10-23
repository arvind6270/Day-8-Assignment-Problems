package Day8;
import java.util.Scanner;

public class TrafficLightSimulator {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter light color (Green/Yellow/Red): ");
	        String light = scanner.next();
	        System.out.print("Enter hour (0–23): ");
	        int hour = scanner.nextInt();

	        if (light.equalsIgnoreCase("Green")) {
	            System.out.println("Go");
	        } else {
	            if (light.equalsIgnoreCase("Red")) {
	                System.out.println("Stop");
	            } else {
	                if (light.equalsIgnoreCase("Yellow")) {
	                    if (hour >= 6 && hour <= 18) {
	                        System.out.println("Slow");
	                    } else {
	                        System.out.println("Stop");
	                    }
	                } else {
	                    System.out.println("Invalid light color");
	                }
	            }
	        }

	        scanner.close();
	    }
	}



