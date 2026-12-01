import java.util.Scanner;

public class WaterHeating {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Collect user input
        System.out.print("Enter the amount of water in kilograms: ");
        double waterMass = input.nextDouble();

        System.out.print("Enter the initial temperature in Celsius: ");
        double initialTemperature = input.nextDouble();

        System.out.print("Enter the final temperature in Celsius: ");
        double finalTemperature = input.nextDouble();

        //Calculate the energy needed
        double Q = waterMass * (finalTemperature - initialTemperature) * 4184;

        //Display the result in Joules
        System.out.println("The energy needed is " + Q + " joules.");

        input.close();
    }
}