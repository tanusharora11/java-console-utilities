import java.util.Scanner;

public class GalaxyWeatherAdvisor {
    public static void run() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Welcome to the Galactic Weather Advisor!");

        System.out.println("Please enter the planet you are on (Earth, Mars, Venus, Jupiter):");
        String planet = scanner.nextLine().toLowerCase();
        
        System.out.println("Please enter the current temperature in Celsius: ");
        double temp = scanner.nextDouble();
        
        String advice = "";
        advice = temp < 0
            ? String.format("It's freezing on %s! Wear a heavy coat.",planet)
            : temp < 15
            ? String.format("It's quite chilly on %s. Wear a jacket.",planet)
            : temp < 25
            ? String.format("The weather on %s is pleasant. A light sweater should be enough.",planet)
            : String.format("It's warm on %s. Wear something light!",planet);
        
        System.out.println(advice);
            
        

        
    }
}
