import java.util.Random;
import java.util.Scanner;

public class Game {

    private static final String[] MOVES = {"Fjallbo", "Oxberg", "Vittsjo", "Jattesta", "Ekenabben"};
    private static final int USER_WINS = 1;
    private static final int COMPUTER_WINS = 2;
    private static final int TIE = 0;
    
  //start of the game
    private static int roundsPlayed = 0;
    private static int userWins = 0; 
    private static int computerWins = 0;

    public static void main(String[] args) {
        printRules();

        Scanner scanner = new Scanner(System.in);

        // Main game loop
        do {
            playRound();

            System.out.print("Do you want to play another round? (y/n): ");
            String playAgain = scanner.next().toLowerCase();

            if (playAgain.equals("n")) {
                break;
            }
        } while (true);

        //when user quits
        printStats(roundsPlayed, userWins, computerWins);

  
    }

    private static void printRules() {
        System.out.println("Welcome to Baggebo Game!");
        System.out.println("Rules:");
        System.out.println("Ekenabben beats Vittsjo, Fjallbo");
        System.out.println("Vittsjo beats Oxberg, Jattesta");
        System.out.println("Oxberg beats Ekenabben, Fjallbo");
        System.out.println("Fjallbo Beats Jattesta, Vittsjo");
        System.out.println("Jattesta beats Ekenabben, Oxberg");
        System.out.println("The computer wins in the event of a tie.\n");
    }

    private static void playRound() {
        Scanner scanner = new Scanner(System.in);

        int userMove = getUserMove(scanner);
        int computerMove = generateComputerMove();

        System.out.println("Computer's move is: " + MOVES[computerMove]);
        System.out.println("Your move is: " + MOVES[userMove]);

        int winner = determineWinner(userMove, computerMove);

        if (winner == TIE) {
            System.out.println("It's a tie!");
        } else if (winner == USER_WINS) {
            System.out.println("You win!");
        } else {
            System.out.println("Computer wins!");
        }

        // updates stats
        roundsPlayed++;
        if (winner == USER_WINS) {
            userWins++;
        } else if (winner == COMPUTER_WINS) {
            computerWins++;
        }

    }


    private static int getUserMove(Scanner scanner) {
        int userMove;
        do {
            System.out.print("Enter your move (Fjallbo, Oxberg, Vittsjo, Jattesta, Ekenabben): ");
            String userInput = scanner.next();
            userMove = convertMoveToInt(userInput);
            if (userMove != -1) {
                return userMove;
            }
            System.out.println("Invalid move. Please enter a valid move.");
        } while (true);
    }

    private static int convertMoveToInt(String move) {
        for (int i = 0; i < MOVES.length; i++) { // valid move
            if (MOVES[i].equalsIgnoreCase(move)) {
                return i;
            }
        }
        return -1;
    }

    private static int generateComputerMove() {
        Random random = new Random();
        return random.nextInt(MOVES.length);
    }

    private static int determineWinner(int userMove, int computerMove) {
        if (userMove == computerMove) {
            return TIE;
        } else if (
                (userMove == 0 && (computerMove == 4 || computerMove == 2)) ||
                (userMove == 1 && (computerMove == 0 || computerMove == 3)) ||
                (userMove == 2 && (computerMove == 1 || computerMove == 4)) ||
                (userMove == 3 && (computerMove == 2 || computerMove == 0)) ||
                (userMove == 4 && (computerMove == 3 || computerMove == 1))
        ) {
            return USER_WINS;
        } else {
            return COMPUTER_WINS;
        }
    }

    private static void printStats(int roundsPlayed, int userWins, int computerWins) {
        System.out.println("\nGame Over!");
        System.out.println("Rounds Played: " + roundsPlayed);
        System.out.println("User Wins: " + userWins);
        System.out.println("Computer Wins: " + computerWins);
    }
}
