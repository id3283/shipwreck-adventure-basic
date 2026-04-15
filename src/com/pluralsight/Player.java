package com.pluralsight;

/**
 * Stores the player's state for the adventure game.
 */
public class Player {
    private String name;
    private int stamina;
    private final int maxStamina;
    private String[] inventory;
    private int itemCount;
    private int solvedChallenges;

    /**
     * Creates a new player with a name and default starting values.
     *
     * @param name the player's name
     */
    public Player(String name) {
        this.name = name;
        this.maxStamina = 25;
        this.stamina = maxStamina;
        this.inventory = new String[10];
        this.itemCount = 0;
        this.solvedChallenges = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStamina() {
        return stamina;
    }

    public void setStamina(int stamina) {
        this.stamina = stamina;

        if (this.stamina < 0) {
            this.stamina = 0;
        }

        if (this.stamina > maxStamina) {
            this.stamina = maxStamina;
        }
    }

    public int getMaxStamina() {
        return maxStamina;
    }

    public int getSolvedChallenges() {
        return solvedChallenges;
    }

    public void addSolvedChallenge() {
        solvedChallenges++;
    }

    public boolean isOutOfStamina() {
        return stamina <= 0;
    }

    public void loseStamina(int amount) {
        setStamina(stamina - amount);
    }

    public void gainStamina(int amount) {
        setStamina(stamina + amount);
    }

    /**
     * Adds an item to the player's inventory if it is not already present.
     *
     * @param item the item to add
     * @return true if the item was added; otherwise false
     */
    public boolean addItem(String item) {
        if (hasItem(item) || itemCount >= inventory.length) {
            return false;
        }

        inventory[itemCount] = item;
        itemCount++;
        return true;
    }

    /**
     * Determines whether the inventory already contains the item.
     *
     * @param item the item to search for
     * @return true if the item exists in the inventory; otherwise false
     */
    public boolean hasItem(String item) {
        for (int i = 0; i < itemCount; i++) {
            if (inventory[i].equalsIgnoreCase(item)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Builds a display string for the player's inventory.
     *
     * @return formatted inventory text
     */
    public String getInventoryText() {
        if (itemCount == 0) {
            return "(empty)";
        }

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < itemCount; i++) {
            builder.append(i + 1)
                    .append(". ")
                    .append(inventory[i]);

            if (i < itemCount - 1) {
                builder.append("\n");
            }
        }

        return builder.toString();
    }
}
