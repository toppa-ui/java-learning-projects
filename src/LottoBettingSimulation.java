
import java.util.*;

public class LottoBettingSimulation {

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    static long balance = 1000; // Starting virtual credits

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("      LOTTO BETTING SYSTEM");
        System.out.println("=================================");

        while (true) {

            System.out.println("\n1. Play Lotto");
            System.out.println("2. Check Balance");
            System.out.println("3. Exit");

            int choice = (int) readNumber(
                    "Choose an option: ", 1, 3
            );

            switch (choice) {

                case 1:
                    balance = playLotto();
                    break;

                case 2:
                    System.out.println(
                            "Your balance: " + balance + " credits"
                    );
                    break;

                case 3:
                    System.out.println("Thank you for playing!");
                    System.out.println(
                            "Final balance: " + balance + " credits"
                    );
                    return;
            }
        }
    }

    // Main Lotto game
    public static long playLotto() {

        if (balance <= 0) {
            System.out.println("You have insufficient credits!");
            return balance;
        }

        System.out.println("\n========== NEW LOTTO GAME ==========");

        System.out.println("Available balance: " + balance);

        long bet = readNumber(
                "Enter your bet amount: ", 1, balance
        );

        balance -= bet;

        // Player selects 6 numbers
        List<Integer> playerNumbers = new ArrayList<>();

        System.out.println("\nSelect your 6 Lotto numbers (1-49):");

        while (playerNumbers.size() < 6) {

            int number = (int) readNumber(
                    "Enter number " + (playerNumbers.size() + 1) + ": ",
                    1, 49
            );

            if (playerNumbers.contains(number)) {
                System.out.println("Number already selected. Try again.");
            } else {
                playerNumbers.add(number);
            }
        }

        Collections.sort(playerNumbers);

        // Generate 6 random winning numbers
        Set<Integer> winningSet = new HashSet<>();

        while (winningSet.size() < 6) {
            winningSet.add(random.nextInt(49) + 1);
        }

        List<Integer> winningNumbers =
                new ArrayList<>(winningSet);

        Collections.sort(winningNumbers);

        // Compare player numbers with winning numbers
        List<Integer> matchedNumbers = new ArrayList<>();

        for (int number : playerNumbers) {

            if (winningNumbers.contains(number)) {
                matchedNumbers.add(number);
            }
        }

        int matches = matchedNumbers.size();

        // Calculate winnings
        int multiplier = getMultiplier(matches);

        long winnings = bet * multiplier;

        balance += winnings;

        // Display results
        System.out.println("\n========== GAME RESULTS ==========");

        System.out.println("Your numbers:    " + playerNumbers);
        System.out.println("Winning numbers: " + winningNumbers);

        System.out.println("Matched numbers: " + matchedNumbers);
        System.out.println("Total matches: " + matches);

        if (winnings > 0) {

            System.out.println("\nCONGRATULATIONS! YOU WON!");
            System.out.println("Payout: " + winnings + " credits");

        } else {

            System.out.println("\nUnfortunately, you did not win.");
            System.out.println("Better luck next time!");

        }

        System.out.println("Remaining balance: " + balance);

        return balance;
    }

    // Determines the payout multiplier
    public static int getMultiplier(int matches) {

        switch (matches) {

            case 6:
                return 1000;

            case 5:
                return 100;

            case 4:
                return 10;

            case 3:
                return 2;

            default:
                return 0;
        }
    }

    // Validates numerical input
    public static long readNumber(
            String message, long min, long max
    ) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine();

            try {

                long number = Long.parseLong(input.trim());

                if (number >= min && number <= max) {
                    return number;
                }

                System.out.println(
                        "Please enter a number between " + min + " and " + max
                );

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter a number.");

            }
        }
    }
}

