// Importing the necessary Java package for handling user input
import java.util.Scanner;

public class ExpenseTracker {
    public static void run() {
        // Create a scanner object to take user input
        Scanner scanner = new Scanner(System.in);
        
        double expenseAdd = 0;

        // Prompt the user to enter their monthly income
        System.out.print("Enter your monthly income: ");
        double income = scanner.nextDouble();
        scanner.nextLine();

        // Initialize variables for expenses
        //TODO
        
        System.out.print("Enter the number of expenses: ");
        int numExpenses = scanner.nextInt();
        scanner.nextLine();

        // Prompt the user to enter the number of expenses they want to track
        // Remember to consume the newline left-over
        //TODO
        
        for (int i = 1; i <= numExpenses; i++) {
            System.out.printf("Enter expense %d: ", i);
            double expense = scanner.nextDouble();
            scanner.nextLine();
            expenseAdd += expense;
        }
        
        System.out.println("");
        
        System.out.printf("Total Income: $%.2f",income);
        System.out.printf("\nTotal Expenses: $%.2f",expenseAdd);
        double remaining = (income - expenseAdd);
        System.out.printf("\nRemaining Balance: $%.2f",remaining);

        
        
        // Loop to track each expense
        //TODO

        // Calculate the remaining balance
        //TODO

        // Display the total income, total expenses, and remaining balance
        //TODO

        // Provide a financial warning if expenses exceed income
        //TODO
    }
}
