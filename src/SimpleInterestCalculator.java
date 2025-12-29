import java.util.Scanner;

public class SimpleInterestCalculator {
    public static void run() {
        Scanner scanner = new Scanner(System.in);
        double p, r, t;

        System.out.println("Welcome to Simple Interest Calculator!");
        

            do {

                System.out.print("Enter principal amount: ");
                p = scanner.nextDouble();
                System.out.print("Enter annual interest rate (in percentage): ");
                r = scanner.nextDouble();
                System.out.print("Enter time period (in years): ");
                t = scanner.nextDouble();
                scanner.nextLine();

                if ((p < 0) || (r < 0) || (t < 0)) {
                    System.out.println("You cannot enter a negative value for P, R, or T!");
                }

            } while ((p < 0) || (r < 0) || (t < 0));

            double simpleInterest = (p*r*t)/100;
            System.out.println(String.format("Simple Interest: $%.2f",simpleInterest));
        }
            
    }

