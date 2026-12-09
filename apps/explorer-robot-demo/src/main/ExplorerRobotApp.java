package main;

import java.util.ArrayList;

/* R-B0T brain */
public class ExplorerRobotApp {

    // fixed: illegal variable names + reserved word
    private int batteryPercent = 100;
    private double sensorValue = 0.75;
    private String robotType = "Explorer";

    // fixed: overflow + wrong type
    private long bigStorage = 8888888888L;

    // fixed: wrong constant type
    private static final int MAX_POWER = 100;

    // fixed: broken array -> dynamic structure
    private ArrayList<String> inventory = new ArrayList<>();

    // fixed: method was not a constructor
    public ExplorerRobotApp() {
        System.out.println("R-B0T booting up...");
    }

    // fixed: missing return value
    public int calculateDistance(int speed, int time) {
        return speed * time;
    }

    // fixed: broken method name/syntax
    public String status() {
        return "Type: " + robotType + " | Battery: " + batteryPercent + "% | Sensor: " + sensorValue;
    }

    // fixed: use constant correctly
    private static final double PI = 3.141592653589793;

    public double circleArea(int radius) {
        // fixed: ^ is XOR, not power
        return PI * radius * radius;
    }

    public void addItem(String item) {
        inventory.add(item);
    }

    public int getInventorySize() {
        return inventory.size();
    }

    public void memoryTest() {
        class ScanReport {
            String message;
            ScanReport(int sector) {
                this.message = "Memory scan sector " + sector + " complete";
            }
        }

        // fixed: i-- caused infinite loop
        for (int i = 0; i < 5; i++) {
            ScanReport temp = new ScanReport(i);
            System.out.println(temp.message);
        }
    }

    public void walk() {
        int steps = 0;

        while (steps < 5) {
            System.out.println("Step " + (steps + 1) + ": walking...");
            steps++; // fixed: steps was never increasing
        }
    }

    public static void main(String[] args) {

        ExplorerRobotApp a = new ExplorerRobotApp(); // fixed: missing 'new'

        System.out.println(a.status());

        int distance = a.calculateDistance(6, 4);
        System.out.println("Distance: " + distance);

        a.addItem("Battery pack");
        a.addItem("Wires");
        a.addItem("Circuit board");
        System.out.println("Inventory size: " + a.getInventorySize());

        System.out.println("Circle area: " + a.circleArea(5));

        a.memoryTest(); // fixed: call exactly once

        a.walk(); // fixed: stop after 5 steps
    }
}
