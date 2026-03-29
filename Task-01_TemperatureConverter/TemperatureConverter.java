import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Temperature Converter: Celsius, Fahrenheit, Kelvin");
        System.out.print("Enter the temperature value: ");
        double value = sc.nextDouble();

        System.out.print("Enter the unit (C/F/K): ");
        String unit = sc.next().toUpperCase();

        switch (unit) {
            case "C":
                double f = (value * 9/5) + 32;
                double k = value + 273.15;
                System.out.printf("%.2f°C = %.2f°F, %.2fK%n", value, f, k);
                break;

            case "F":
                double c = (value - 32) * 5/9;
                double k2 = c + 273.15;
                System.out.printf("%.2f°F = %.2f°C, %.2fK%n", value, c, k2);
                break;

            case "K":
                double c2 = value - 273.15;
                double f2 = (c2 * 9/5) + 32;
                System.out.printf("%.2fK = %.2f°C, %.2f°F%n", value, c2, f2);
                break;

            default:
                System.out.println("Invalid unit! Please enter C, F, or K.");
        }

        sc.close();
    }
}
