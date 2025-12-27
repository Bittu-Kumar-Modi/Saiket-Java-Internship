package Task2_Temperature_Converter;

import java.util.Scanner;

class Temperature_Converter {

    // Method to convert Celsius to Fahrenheit
    double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    // Method to convert Fahrenheit to Celsius
    double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Temperature_Converter tc = new Temperature_Converter();
        int choice;
        char again;

        do {
            System.out.println("\n--- Temperature Converter ---");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.print("Enter your choice (1 or 2): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter temperature in Celsius: ");
                    double c = sc.nextDouble();
                    System.out.println("Temperature in Fahrenheit: " 
                        + tc.celsiusToFahrenheit(c));
                    break;

                case 2:
                    System.out.print("Enter temperature in Fahrenheit: ");
                    double f = sc.nextDouble();
                    System.out.println("Temperature in Celsius: " 
                        + tc.fahrenheitToCelsius(f));
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

            System.out.print("Do you want to convert again? (y/n): ");
            again = sc.next().charAt(0);

        } while (again == 'y' || again == 'Y');

        sc.close();
        System.out.println("Temperature Converter closed.");
    }
}
