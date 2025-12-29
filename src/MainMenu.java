import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Java Console Utilities!\nThis is a collection of the initial programs I had created throughout my Java journey");
        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("USER INPUTS:");
        System.out.println("1 -> Expense Tracker");
        System.out.println("2 -> Galaxy Weather Advisor");
        System.out.println("3 -> Simple Interest Calculator");
        System.out.println("4 -> Day of Week");
        System.out.println("5 -> Trade Profit Calculator");
        System.out.println("--------------------------------------------------------------------------------------");
        
        while (true) {
        System.out.println("Enter input: ");
        int input = scanner.nextInt();
        scanner.nextLine();

        switch (input) {
            case 1: ExpenseTracker.run();
            break;
            case 2: GalaxyWeatherAdvisor.run();
            break;
            case 3: SimpleInterestCalculator.run();
            break;
            case 4: DayOfWeek.run();
            break;
            case 5: TradeProfitCalculator.run();
            break;
            default:
                System.out.println("Invalid Input! Please try again.");
        }
        
        System.out.println("Do you wish to continue?(yes/no): ");
        String cont = scanner.nextLine();

        if (cont.toLowerCase().charAt(0) == 'n') {
            break;
        }

        }
        scanner.close();
    }
}
