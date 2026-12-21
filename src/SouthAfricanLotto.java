
import java.util.*;
import java.text.NumberFormat;

public class SouthAfricanLotto {

    static Scanner input = new Scanner(System.in);
    static Random random = new Random();

    static double balance = 1000.00;

    static final double TICKET_PRICE = 5.00;

    // Sample estimates for the variable prize divisions.
    // These are NOT live official prize amounts.
    static final double JACKPOT = 15_000_000.00;
    static final double FIVE_BONUS = 400_000.00;
    static final double FIVE_NUMBERS = 40_000.00;

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n====================================");
            System.out.println("       SOUTH AFRICAN LOTTO");
            System.out.println("====================================");

            System.out.println("1. Play Lotto");
            System.out.println("2. Check Account Balance");
            System.out.println("3. Exit");

            System.out.println("\nBalance: " + money(balance));

            int choice = readNumber("Select option: ", 1, 3);

            switch (choice) {

                case 1:
                    playLotto();
                    break;

                case 2:
                    System.out.println(
                            "Your balance is: " + money(balance)
                    );
                    break;

                case 3:
                    System.out.println("\nThank you for playing!");
                    System.out.println(
                            "Final balance: " + money(balance)
                    );
                    return;
            }
        }
    }

    public static void playLotto() {

        if (balance < TICKET_PRICE) {

            System.out.println("Insufficient balance!");
            return;
        }

        System.out.println("\n========== LOTTO ENTRY ==========");

        System.out.println("Ticket price: " + money(TICKET_PRICE));

        Set<Integer> playerNumbers = new TreeSet<>();

        System.out.println("\nChoose SIX numbers between 1 and 52.");

        while (playerNumbers.size() < 6) {

            int number = readNumber(
                    "Enter number " + (playerNumbers.size() + 1) + ": ",
                    1, 52
            );

            if (!playerNumbers.add(number)) {

                System.out.println(
                        "Number already selected. Choose another."
                );
            }
        }

        // Confirm the entry
        balance -= TICKET_PRICE;

        System.out.println("\n====================================");
        System.out.println("           BET CONFIRMED!");
        System.out.println("====================================");

        System.out.println("Your Lotto numbers: " + playerNumbers);

        System.out.println("Ticket cost: " + money(TICKET_PRICE));

        System.out.println("Your entry was successful!");

        // Generate winning numbers
        List<Integer> numbers = new ArrayList<>();

        for (int i = 1; i <= 52; i++) {
            numbers.add(i);
        }

        Collections.shuffle(numbers);

        Set<Integer> winningNumbers =
                new TreeSet<>(numbers.subList(0, 6));

        int bonusBall = numbers.get(6);

        // Find matched numbers
        List<Integer> matches = new ArrayList<>();

        for (int number : playerNumbers) {

            if (winningNumbers.contains(number)) {
                matches.add(number);
            }
        }

        int matchCount = matches.size();

        boolean bonusMatched = playerNumbers.contains(bonusBall);

        // Display winning draw
        System.out.println("\n========== DRAW RESULTS ==========");

        System.out.println("Your numbers: " + playerNumbers);

        System.out.println("Winning numbers: " + winningNumbers);

        System.out.println("Bonus ball: " + bonusBall);

        System.out.println("Matched numbers: " + matches);

        System.out.println("Total matches: " + matchCount);

        System.out.println("Bonus ball matched: " + bonusMatched);

        // Determine winning division
        int division = getDivision(matchCount, bonusMatched);

        double winnings = getPrize(division);

        balance += winnings;

        // Display winnings
        System.out.println("\n====================================");
        System.out.println("             RESULTS");
        System.out.println("====================================");

        if (division > 0) {

            System.out.println("CONGRATULATIONS!");

            System.out.println("Winning Division: " + division);

            System.out.println("Winning category: " +
                    getDivisionName(division));

            System.out.println(
                    "MONEY WON: " + money(winnings)
            );

        } else {

            System.out.println("Unfortunately, you did not win.");

            System.out.println("Winning Division: None");

            System.out.println("MONEY WON: R0.00");
        }

        System.out.println("------------------------------------");

        System.out.println(
                "Ticket cost: " + money(TICKET_PRICE)
        );

        System.out.println(
                "Net result: " + money(winnings - TICKET_PRICE)
        );

        System.out.println(
                "NEW ACCOUNT BALANCE: " + money(balance)
        );

        System.out.println("====================================");
    }

    // Check Lotto prize division
    public static int getDivision(
            int matches, boolean bonus
    ) {

        if (matches == 6) {
            return 1;
        }

        if (matches == 5 && bonus) {
            return 2;
        }

        if (matches == 5) {
            return 3;
        }

        if (matches == 4 && bonus) {
            return 4;
        }

        if (matches == 4) {
            return 5;
        }

        if (matches == 3 && bonus) {
            return 6;
        }

        if (matches == 2 && bonus) {
            return 7;
        }

        if (matches == 3) {
            return 8;
        }

        return 0;
    }

    // Calculate simulated winnings
    public static double getPrize(int division) {

        switch (division) {

            case 1:
                return JACKPOT;

            case 2:
                return FIVE_BONUS;

            case 3:
                return FIVE_NUMBERS;

            case 4:
                return 4000.00;

            case 5:
                return 200.00;

            case 6:
                return 200.00;

            case 7:
                return 30.00;

            case 8:
                return 20.00;

            default:
                return 0.00;
        }
    }

    // Prize division descriptions
    public static String getDivisionName(int division) {

        switch (division) {

            case 1: return "MATCH 6 - JACKPOT";
            case 2: return "MATCH 5 + BONUS";
            case 3: return "MATCH 5";
            case 4: return "MATCH 4 + BONUS";
            case 5: return "MATCH 4";
            case 6: return "MATCH 3 + BONUS";
            case 7: return "MATCH 2 + BONUS";
            case 8: return "MATCH 3";

            default: return "NO WIN";
        }
    }

    // Input validation
    public static int readNumber(
            String message, int min, int max
    ) {

        while (true) {

            System.out.print(message);

            try {

                int number = Integer.parseInt(
                        input.nextLine().trim()
                );

                if (number >= min && number <= max) {
                    return number;
                }

            } catch (NumberFormatException e) {

                // Handle invalid input
            }

            System.out.println(
                    "Enter a number between " + min + " and " + max
            );
        }
    }

    // Format money in South African Rand
    public static String money(double amount) {

        return "R" + String.format(
                java.util.Locale.US, "%,.2f", amount
        );
    }
}

