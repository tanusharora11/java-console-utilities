// Importing the necessary Java package for handling user input
import java.util.Scanner;

public class TradeProfitCalculator {

    public static void run() {

        boolean isProfit = false;
        boolean isLoss = false;

        // Create a scanner object to take user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the cost price and selling price
        System.out.println("Enter the cost price of the item:");
        double costPrice = scanner.nextDouble();

        System.out.println("Enter the selling price of the item:");
        double sellingPrice = scanner.nextDouble();

        double profit = (sellingPrice - costPrice);
        double loss = (costPrice - sellingPrice);

        // Calculate the profit or loss
        //TODO
        if (sellingPrice > costPrice) {
            isProfit = true;
            System.out.println("Profit: " + profit);
        }

        else if (sellingPrice < costPrice) {
            isLoss = true;
            System.out.println("Loss: " + loss);
        }

        else {
            System.out.println("No Profit/Loss");
        }

        // Display the result with relational operators
        //TODO


        // Demonstrate unary operators
        //TODO

        System.out.println("\nDemonstrating Unary Operators:");
        System.out.println("Initial units sold: 10");
        int initSold = 10;
        initSold++;
        System.out.println("Units sold after increment: " + (initSold));
        initSold--;
        System.out.println("Units sold after decrement: " + (initSold));


        // Demonstrate compound operators
        //TODO

        System.out.println("\nDemonstrating Compound Operators:");
        
        if (isProfit) {
            double profitTotal = (profit * initSold);
            System.out.println("Total profit after selling " + initSold + " units: $" + profitTotal);
        }

        else if (isLoss) {
            double lossTotal = (loss * initSold);
            System.out.println("Total loss after selling " + initSold + " units: $" + lossTotal);
        }

        else {
            System.out.println("No profit or loss");
        }


        // Use the modulo operator
        // After incrementing and decrementing, unitsSold is back to 10
        // So, the modulo operation is done on 10
        //TODO

        System.out.println("\nDemonstrating Modulo Operator:");
        System.out.println("Remainder when units sold is divided by 3: " + (initSold % 3));
        
        
    }
}
