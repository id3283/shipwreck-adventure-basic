package com.pluralsight;

import java.util.Scanner;

/**
 * A beginner-friendly console adventure game with a nautical theme.
 * The player explores Windward Key and solves Java-themed problems
 * in order to escape the island.
 */
public class ShipwreckAdventureGame {
    private static final String ROPE = "Rope";
    private static final String LENS = "Brass Lens";
    private static final String CHART = "Navigation Chart";
    private static final String SAILCLOTH = "Sailcloth";

    private static final int WRONG_ANSWER_COST = 3;
    private static final int REST_GAIN = 4;

    private static boolean beachComplete = false;
    private static boolean jungleComplete = false;
    private static boolean tidePoolComplete = false;
    private static boolean boathouseComplete = false;
    private static boolean lighthouseLit = false;
    private static boolean campRestUsed = false;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        displayTitle();
        Player player = createPlayer(scanner);
        Dinghy dinghy = new Dinghy();

        runGame(scanner, player, dinghy);

        scanner.close();
    }

    /**
     * Displays the title screen.
     */
    public static void displayTitle() {
        System.out.println("==================================================");
        System.out.println("        THE WRECK OF WINDWARD KEY");
        System.out.println("==================================================");
        System.out.println("A beginner Java adventure game");
        System.out.println();
        System.out.println("A storm has shattered your ship on a lonely island.");
        System.out.println("To escape, you must gather supplies, relight the");
        System.out.println("lighthouse, and repair a small dinghy.");
        System.out.println();
        System.out.println("Every major obstacle is solved with a Java question.");
        System.out.println("Wrong answers cost stamina, so choose carefully.");
        System.out.println();
    }

    /**
     * Prompts the player for a name and creates the player object.
     *
     * @param scanner the scanner used for input
     * @return the new player
     */
    public static Player createPlayer(Scanner scanner) {
        System.out.print("What is your sailor's name? ");
        String name = scanner.nextLine().trim();

        if (name.length() == 0) {
            name = "Sailor";
        }

        System.out.println();
        System.out.println("Welcome, " + name + ".");
        System.out.println("The surf is rough, the sky is clearing, and your only chance");
        System.out.println("is to think clearly and work your way around the island.");
        System.out.println();

        return new Player(name);
    }

    /**
     * Runs the main game loop.
     *
     * @param scanner the scanner used for input
     * @param player the player
     * @param dinghy the dinghy to repair
     */
    public static void runGame(Scanner scanner, Player player, Dinghy dinghy) {
        boolean gameOver = false;

        while (!gameOver && !player.isOutOfStamina()) {
            displayStatus(player, dinghy);
            displayMenu();

            String choice = readTrimmedLine(scanner);
            System.out.println();

            switch (choice.toUpperCase()) {
                case "A":
                    exploreBeach(scanner, player);
                    break;
                case "B":
                    exploreJungle(scanner, player);
                    break;
                case "C":
                    searchTidePool(scanner, player);
                    break;
                case "D":
                    visitBoathouse(scanner, player);
                    break;
                case "E":
                    climbLighthouse(scanner, player);
                    break;
                case "F":
                    gameOver = checkCove(player, dinghy);
                    break;
                case "G":
                    restAtCamp(player);
                    break;
                case "I":
                    showInventory(player);
                    break;
                case "Q":
                    System.out.println("You decide to wait for another ship and end your attempt.");
                    gameOver = true;
                    break;
                default:
                    System.out.println("That is not a valid choice. Choose one of the menu letters.");
                    System.out.println();
                    break;
            }
        }

        if (player.isOutOfStamina()) {
            displayLossEnding(player);
        }
    }

    /**
     * Displays the player's current status.
     *
     * @param player the player
     * @param dinghy the dinghy
     */
    public static void displayStatus(Player player, Dinghy dinghy) {
        System.out.println("--------------------------------------------------");
        System.out.println("Captain: " + player.getName());
        System.out.println("Stamina: " + player.getStamina() + "/" + player.getMaxStamina());
        System.out.println("Challenges solved: " + player.getSolvedChallenges() + "/5");
        System.out.println("Lighthouse lit: " + yesOrNo(lighthouseLit));
        System.out.println("Dinghy ready: " + yesOrNo(dinghy.isReadyToLaunch()));
        System.out.println("--------------------------------------------------");
    }

    /**
     * Displays the main menu.
     */
    public static void displayMenu() {
        System.out.println("Where do you want to go?");
        System.out.println(" A) Search the beach wreckage");
        System.out.println(" B) Follow the jungle path");
        System.out.println(" C) Explore the tide-pool cave");
        System.out.println(" D) Visit the old boathouse");
        System.out.println(" E) Climb to the lighthouse");
        System.out.println(" F) Check the cove and dinghy");
        System.out.println(" G) Rest at your driftwood campfire");
        System.out.println(" I) Check inventory");
        System.out.println(" Q) Quit");
        System.out.print("Choose: ");
    }

    /**
     * Searches the beach and awards rope after a Scanner question.
     *
     * @param scanner the scanner used for input
     * @param player the player
     */
    public static void exploreBeach(Scanner scanner, Player player) {
        if (beachComplete) {
            System.out.println("You search the beach again and find nothing new but gull feathers.");
            System.out.println();
            return;
        }

        System.out.println("Broken spars and cargo crates lie along the sand.");
        System.out.println("One crate is stamped: 'Captain's Emergency Kit'.");
        System.out.println("A brass plate asks a question before the latch will open.");
        System.out.println();

        String question = "To read keyboard input in Java using System.in, which class do you create?";
        String[] options = {
                "Scanner",
                "Math",
                "StringBuilder",
                "switch"
        };

        boolean correct = askQuestion(
                scanner,
                player,
                question,
                options,
                "A",
                "The latch clicks open. Inside is a sturdy length of rope.",
                "Think about the class used in the workbook examples for keyboard input."
        );

        if (correct) {
            beachComplete = true;
            player.addItem(ROPE);
            player.addSolvedChallenge();
            System.out.println("Item added: " + ROPE);
            System.out.println();
        }
    }

    /**
     * Explores the jungle and awards a lens after a String comparison question.
     *
     * @param scanner the scanner used for input
     * @param player the player
     */
    public static void exploreJungle(Scanner scanner, Player player) {
        if (jungleComplete) {
            System.out.println("You pass the carved signpost again. The jungle is quiet now.");
            System.out.println();
            return;
        }

        System.out.println("A weathered signpost blocks the path with the word NORTH carved into it.");
        System.out.println("To turn the sign and reveal a hidden compartment, you must choose the");
        System.out.println("correct way to compare a player's text command.");
        System.out.println();

        String question = "Which code correctly checks whether direction means north, ignoring capitalization?";
        String[] options = {
                "direction == \"north\"",
                "direction.equalsIgnoreCase(\"north\")",
                "direction = \"north\"",
                "direction.compare(\"north\")"
        };

        boolean correct = askQuestion(
                scanner,
                player,
                question,
                options,
                "B",
                "The sign swings aside. In a hollow behind it you find a polished brass lens.",
                "Remember: Java strings should be compared with equals() or equalsIgnoreCase(), not ==."
        );

        if (correct) {
            jungleComplete = true;
            player.addItem(LENS);
            player.addSolvedChallenge();
            System.out.println("Item added: " + LENS);
            System.out.println();
        }
    }

    /**
     * Explores the tide pool cave and awards the chart after an array question.
     *
     * @param scanner the scanner used for input
     * @param player the player
     */
    public static void searchTidePool(Scanner scanner, Player player) {
        if (tidePoolComplete) {
            System.out.println("The tide pool cave is damp and echoing, but you already claimed its prize.");
            System.out.println();
            return;
        }

        System.out.println("In a shallow cave, three shell markers point toward a sealed tube.");
        System.out.println("A note beside it reads: 'Only those who understand indexes may claim this chart.'");
        System.out.println();

        String question = "If String[] clues has 3 entries, which expression gets the first clue?";
        String[] options = {
                "clues[1]",
                "clues[0]",
                "clues[-1]",
                "clues[3]"
        };

        boolean correct = askQuestion(
                scanner,
                player,
                question,
                options,
                "B",
                "The tube slides free from the rocks. Inside is a dry navigation chart.",
                "Java array indexes start at 0, not 1."
        );

        if (correct) {
            tidePoolComplete = true;
            player.addItem(CHART);
            player.addSolvedChallenge();
            System.out.println("Item added: " + CHART);
            System.out.println();
        }
    }

    /**
     * Visits the boathouse and awards sailcloth after a loop question.
     *
     * @param scanner the scanner used for input
     * @param player the player
     */
    public static void visitBoathouse(Scanner scanner, Player player) {
        if (boathouseComplete) {
            System.out.println("You step into the boathouse again. The spare sail rack is empty now.");
            System.out.println();
            return;
        }

        System.out.println("The old boathouse door rattles in the wind.");
        System.out.println("A rusted crank controls the loft where spare sailcloth is stored.");
        System.out.println("The crank asks what structure should repeat until a condition becomes false.");
        System.out.println();

        String question = "Which Java structure is a natural fit when an action repeats while a condition is true?";
        String[] options = {
                "if statement",
                "while loop",
                "constructor",
                "package"
        };

        boolean correct = askQuestion(
                scanner,
                player,
                question,
                options,
                "B",
                "The crank turns smoothly and lowers a folded piece of sailcloth.",
                "Look for the structure specifically designed to keep repeating."
        );

        if (correct) {
            boathouseComplete = true;
            player.addItem(SAILCLOTH);
            player.addSolvedChallenge();
            System.out.println("Item added: " + SAILCLOTH);
            System.out.println();
        }
    }

    /**
     * Climbs to the lighthouse and lights it after a switch question.
     *
     * @param scanner the scanner used for input
     * @param player the player
     */
    public static void climbLighthouse(Scanner scanner, Player player) {
        if (lighthouseLit) {
            System.out.println("The lighthouse already burns over the sea like a bright star.");
            System.out.println();
            return;
        }

        if (!player.hasItem(ROPE)) {
            System.out.println("The spiral stairs have collapsed in places. Without rope, the climb is too dangerous.");
            System.out.println();
            return;
        }

        if (!player.hasItem(LENS)) {
            System.out.println("At the top, the lantern housing is empty. You still need a replacement lens.");
            System.out.println();
            return;
        }

        System.out.println("You haul yourself up the cracked lighthouse stairs with the rope.");
        System.out.println("The brass lens fits, but the signal console has three modes: LIGHT, HORN, and BELL.");
        System.out.println("You must choose the Java statement best suited for one of several menu actions.");
        System.out.println();

        String question = "Which Java statement is a good fit for running one of several actions based on a menu choice?";
        String[] options = {
                "switch",
                "import",
                "final",
                "package"
        };

        boolean correct = askQuestion(
                scanner,
                player,
                question,
                options,
                "A",
                "The lantern roars to life. A beam sweeps across the darkening sea.",
                "Think about the control structure taught for menus with several choices."
        );

        if (correct) {
            lighthouseLit = true;
            player.addSolvedChallenge();
            System.out.println();
        }
    }

    /**
     * Checks the cove, applies the gathered repairs, and launches the dinghy when ready.
     *
     * @param player the player
     * @param dinghy the dinghy
     * @return true if the player wins the game; otherwise false
     */
    public static boolean checkCove(Player player, Dinghy dinghy) {
        System.out.println("In a calm cove, a small dinghy rocks against a stone mooring post.");

        if (player.hasItem(ROPE) && !dinghy.isMastRepaired()) {
            dinghy.setMastRepaired(true);
            System.out.println("You lash the cracked mast tight with the rope.");
        }

        if (player.hasItem(SAILCLOTH) && !dinghy.isSailInstalled()) {
            dinghy.setSailInstalled(true);
            System.out.println("You rig the spare sailcloth as a workable sail.");
        }

        if (player.hasItem(CHART) && !dinghy.isChartStored()) {
            dinghy.setChartStored(true);
            System.out.println("You tuck the navigation chart into a dry locker under the bench.");
        }

        if (!dinghy.isReadyToLaunch()) {
            System.out.println();
            System.out.println("The dinghy is not ready yet.");
            System.out.println(buildMissingDinghyText(player, dinghy));
            System.out.println();
            return false;
        }

        if (!lighthouseLit) {
            System.out.println();
            System.out.println("The dinghy is repaired, but launching in the dark would be too dangerous.");
            System.out.println("You still need to light the lighthouse before you can leave safely.");
            System.out.println();
            return false;
        }

        displayWinEnding(player);
        return true;
    }

    /**
     * Allows the player to rest once during the game.
     *
     * @param player the player
     */
    public static void restAtCamp(Player player) {
        if (campRestUsed) {
            System.out.println("Your campfire has already burned down to coals. There is no time for another long rest.");
            System.out.println();
            return;
        }

        campRestUsed = true;
        player.gainStamina(REST_GAIN);

        System.out.println("You warm your hands at the campfire, eat a little dried fruit, and gather yourself.");
        System.out.println("You recover " + REST_GAIN + " stamina.");
        System.out.println();
    }

    /**
     * Shows the inventory.
     *
     * @param player the player
     */
    public static void showInventory(Player player) {
        System.out.println("Inventory:");
        System.out.println(player.getInventoryText());
        System.out.println();
    }

    /**
     * Asks a multiple-choice question.
     *
     * @param scanner the scanner used for input
     * @param player the player
     * @param question the question text
     * @param options the answer options
     * @param correctAnswer the correct letter
     * @param successMessage the text to show when correct
     * @param hint the text to show when incorrect
     * @return true if the player answered correctly; otherwise false
     */
    public static boolean askQuestion(
            Scanner scanner,
            Player player,
            String question,
            String[] options,
            String correctAnswer,
            String successMessage,
            String hint
    ) {
        System.out.println(question);

        char optionLetter = 'A';
        for (String option : options) {
            System.out.println(" " + optionLetter + ") " + option);
            optionLetter++;
        }

        System.out.print("Your answer: ");
        String answer = readTrimmedLine(scanner);
        System.out.println();

        if (answer.equalsIgnoreCase(correctAnswer)) {
            System.out.println(successMessage);
            return true;
        }

        player.loseStamina(WRONG_ANSWER_COST);
        System.out.println("The mechanism stays locked.");
        System.out.println(hint);
        System.out.println("You lose " + WRONG_ANSWER_COST + " stamina.");
        System.out.println();
        return false;
    }

    /**
     * Creates the missing-requirements text for the dinghy.
     *
     * @param player the player
     * @param dinghy the dinghy
     * @return formatted missing requirements text
     */
    public static String buildMissingDinghyText(Player player, Dinghy dinghy) {
        StringBuilder builder = new StringBuilder();

        if (!dinghy.isMastRepaired()) {
            if (player.hasItem(ROPE)) {
                builder.append(" - The mast still needs to be lashed into place.\n");
            } else {
                builder.append(" - You still need rope for the mast.\n");
            }
        }

        if (!dinghy.isSailInstalled()) {
            builder.append(" - You still need sailcloth.\n");
        }

        if (!dinghy.isChartStored()) {
            builder.append(" - You still need the navigation chart.\n");
        }

        return builder.toString();
    }

    /**
     * Displays the winning ending.
     *
     * @param player the player
     */
    public static void displayWinEnding(Player player) {
        System.out.println();
        System.out.println("You push the dinghy into the silver water and catch the wind.");
        System.out.println("The lighthouse beam keeps you clear of the rocks, and before midnight");
        System.out.println("a passing cutter sees your signal and takes you aboard.");
        System.out.println();
        System.out.println("Congratulations, " + player.getName() + "!");
        System.out.println("You escaped Windward Key.");
        System.out.println("Challenges solved: " + player.getSolvedChallenges() + "/5");
        System.out.println("Stamina remaining: " + player.getStamina());
        System.out.println();
    }

    /**
     * Displays the losing ending.
     *
     * @param player the player
     */
    public static void displayLossEnding(Player player) {
        System.out.println();
        System.out.println("Your strength gives out before the repairs are finished.");
        System.out.println("You retreat to the sand and watch the dark sea in silence.");
        System.out.println();
        System.out.println(player.getName() + ", your attempt ends here.");
        System.out.println("Challenges solved: " + player.getSolvedChallenges() + "/5");
        System.out.println();
    }

    /**
     * Reads a line and trims leading and trailing spaces.
     *
     * @param scanner the scanner used for input
     * @return trimmed input
     */
    public static String readTrimmedLine(Scanner scanner) {
        return scanner.nextLine().trim();
    }

    /**
     * Converts a boolean value to friendly text.
     *
     * @param value the boolean value
     * @return Yes or No
     */
    public static String yesOrNo(boolean value) {
        if (value) {
            return "Yes";
        }

        return "No";
    }
}
