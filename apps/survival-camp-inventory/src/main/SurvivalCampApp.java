package main;

import java.util.HashMap;

/* Run survival camp */
public class SurvivalCampApp {
    public static void main(String[] args) {

        // Create camp
        CampMap camp = new CampMap("Survival Camp", 5, 5);

        System.out.println("Welcome to your survival camp!");

        // Place required items
        camp.placeItem(0, 0, Item.TENT);
        camp.placeItem(1, 1, Item.SURVIVOR);
        camp.placeItem(1, 2, Item.SURVIVOR);
        camp.placeItem(2, 2, Item.FIRE);
        camp.placeItem(3, 3, Item.MAGIC);
        camp.placeItem(4, 0, Item.WATER);
        camp.placeItem(4, 4, Item.WATER);

        // Display camp
        camp.displayCamp();

        // Call action method
        camp.calculateScore();

        // Count inventory
        HashMap<Item, Integer> inventory = new HashMap<>();
        for (Item it : Item.values()) {
            inventory.put(it, 0);
        }

        Item[][] grid = camp.getGrid();
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                Item it = grid[r][c];
                inventory.put(it, inventory.get(it) + 1);
            }
        }

        // Print counts
        System.out.println("\n--- Inventory ---");
        for (Item it : Item.values()) {
            System.out.println(it + ": " + inventory.get(it));
        }

        // Score from counts
        int score = 0;
        score += inventory.get(Item.TENT) * 5;
        score += inventory.get(Item.SURVIVOR) * 10;
        score += inventory.get(Item.FIRE) * 3;
        score += inventory.get(Item.WATER) * 4;
        score += inventory.get(Item.MAGIC) * 20;
        score += inventory.get(Item.ALIEN) * -15;

        System.out.println("\nScore (from inventory): " + score);
    }
}

