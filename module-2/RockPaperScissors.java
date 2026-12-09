import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        //Generate random number between 1 & 3
        int computer = random.nextInt(3) + 1;

        //Prompt user for their selection
        System.out.println("Rock-Paper-Scissors");
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");
        System.out.print("Enter your choice (1-3): ");

        int user = input.nextInt();

        //Validate the user's selection
        if (user < 1 || user > 3) {
            System.out.println("Invalid choise. Please select a number between 1 and 3.");
            input.close();
            return;
        }
        
        String[] choices = {"Rock", "Paper", "Scissors"};

        //Display both selections
        System.out.println("Computer chose: " + choices[computer -1]);
        System.out.println("You chose: " + choices[user - 1]);
        
        //Determine the winner
        if (user == computer) {
            System.out.println("It's a tie!");
        } else if ((user == 1 && computer == 3) || (user == 2 && computer == 1) || (user == 3 && computer == 2)) {
            System.out.println("You win!");
        } else {
            System.out.println("Computer wins!");
        }
        input.close();
    }
}
