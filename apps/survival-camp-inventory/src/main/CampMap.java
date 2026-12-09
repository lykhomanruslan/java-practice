package main;

/* Camp grid handling */
public class CampMap {

    private String campName;
    private int rows;
    private int cols;
    private Item[][] grid;

    /* Init camp */
    public CampMap(String campName, int rows, int cols) {
        this.campName = campName;
        this.rows = rows;
        this.cols = cols;
        this.grid = new Item[rows][cols];
        fillWithEmpty();
        System.out.println("Camp created: " + campName + " (" + rows + "x" + cols + ")");
    }

    /* Fill with EMPTY */
    public void fillWithEmpty() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = Item.EMPTY;
            }
        }
        System.out.println("Grid filled with EMPTY.");
    }

    /* Place item */
    public void placeItem(int row, int col, Item item) {
        if (!isInBounds(row, col)) {
            System.out.println("Cannot place item: out of bounds (" + row + ", " + col + ")");
            return;
        }
        grid[row][col] = item;
        System.out.println("Placed " + item + " at (" + row + ", " + col + ")");
    }

    /* Show camp */
    public void displayCamp() {
        System.out.println("\n=== " + campName + " Map ===");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                System.out.print(symbolFor(grid[r][c]) + " ");
            }
            System.out.println();
        }
    }

    /* Camp score */
    public int calculateScore() {
        int score = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Item it = grid[r][c];

                if (it == Item.TENT) score += 5;
                else if (it == Item.SURVIVOR) score += 10;
                else if (it == Item.FIRE) score += 3;
                else if (it == Item.WATER) score += 4;
                else if (it == Item.MAGIC) score += 20;
                else if (it == Item.ALIEN) score -= 15;
            }
        }

        System.out.println("Camp score: " + score);
        return score;
    }

    /* Get grid */
    public Item[][] getGrid() {
        return grid;
    }

    /* Bounds check */
    private boolean isInBounds(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    /* Print symbol */
    private String symbolFor(Item item) {
        if (item == Item.EMPTY) return ".";
        if (item == Item.TENT) return "T";
        if (item == Item.SURVIVOR) return "S";
        if (item == Item.FIRE) return "F";
        if (item == Item.WATER) return "W";
        if (item == Item.MAGIC) return "M";
        if (item == Item.ALIEN) return "A";
        return "?";
    }
}

