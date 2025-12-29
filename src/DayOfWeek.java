import java.util.Scanner;

public class DayOfWeek {
    public static void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter day number: ");
        int day = scanner.nextInt();
        
        String dayName;
        switch (day) {
        case 1:
            dayName = "Monday";
            break;
        case 2:
            dayName = "Tuesday";
            break;
        case 3:
            dayName = "Wednesday";
            break;
        case 4:
            dayName = "Thursday";
            break;
        case 5:
            dayName = "Friday";
            break;
        case 6:
            dayName = "Saturday";
            break;
        case 7:
            dayName = "Sunday";
            break;
        default:
            dayName = "No such day!";
            break;
        };
        
        System.out.println(dayName);

        
    }
}
