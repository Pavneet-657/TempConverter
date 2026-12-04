import java.util.Scanner;

public class TempConvProgram {

  private static final int CELSIUS_TO_FAHRENHEIT = 1;
  private static final int FAHRENHEIT_TO_CELSIUS = 2;
  private static final int CELSIUS_TO_KELVIN = 3;
  private static final int EXIT = 4;

  public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) {
      while (true) {
        displayMenu();

        int userChoice = readMenuChoice(scanner);

        if (userChoice == EXIT) {
          System.out.println("Thank you! Goodbye.");
          break;
        }

        double temperature = readTemperature(scanner);
        double result = convertTemperature(userChoice, temperature);

        System.out.println("Result: " + result);
      }
    }
  }

  private static void displayMenu() {
    System.out.println("\n=== Temperature Converter ===");
    System.out.println("1. Celsius to Fahrenheit");
    System.out.println("2. Fahrenheit to Celsius");
    System.out.println("3. Celsius to Kelvin");
    System.out.println("4. Exit");
  }

  private static int readMenuChoice(Scanner scanner) {
    while (true) {
      System.out.print("Enter your choice: ");

      if (scanner.hasNextInt()) {
        int choice = scanner.nextInt();

        if (choice >= CELSIUS_TO_FAHRENHEIT && choice <= EXIT) {
          return choice;
        }
      } else {
        scanner.next();
      }

      System.out.println(
              "Invalid choice. Please enter a number between 1 and 4.");
    }
  }

  private static double readTemperature(Scanner scanner) {
    while (true) {
      System.out.print("Enter temperature: ");

      if (scanner.hasNextDouble()) {
        double temperature = scanner.nextDouble();

        if (Double.isFinite(temperature)) {
          return temperature;
        }
      } else {
        scanner.next();
      }

      System.out.println("Invalid temperature. Please enter a valid number.");
    }
  }

  private static double convertTemperature(int choice, double temperature) {
    return switch (choice) {
      case CELSIUS_TO_FAHRENHEIT ->
              TemperatureConverter.convertCelsiusToFahrenheit(temperature);

      case FAHRENHEIT_TO_CELSIUS ->
              TemperatureConverter.convertFahrenheitToCelsius(temperature);

      case CELSIUS_TO_KELVIN ->
              TemperatureConverter.convertCelsiusToKelvin(temperature);

      default -> throw new IllegalArgumentException("Invalid conversion choice.");
    };
  }
}