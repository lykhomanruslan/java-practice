package main;

public class Homelander {

    private String name;
    private int powerLevel;         // 0..100
    private int confidence;         // 0..100
    private boolean hasLaserVision; // ability flag

    public Homelander(String name, int powerLevel, int confidence, boolean hasLaserVision) {
        this.name = name;
        this.powerLevel = clamp(powerLevel, 0, 100);
        this.confidence = clamp(confidence, 0, 100);
        this.hasLaserVision = hasLaserVision;
    }

    //Shows a dramatic “hero landing” and changes confidence a bit.
    public void heroLanding() {
        System.out.println(name + " makes a dramatic hero landing!");
        confidence = clamp(confidence + 10, 0, 100);
        System.out.println("Confidence increased to " + confidence + ".");
    }

    //Uses laser vision (if available).
    public void useLaserVision() {
        if (!hasLaserVision) {
            System.out.println(name + " tries to use laser vision... but doesn't have that ability.");
            return;
        }

        if (powerLevel < 30) {
            System.out.println(name + " uses laser vision, but the power is low today.");
        } else {
            System.out.println(name + " uses laser vision precisely to cut through a metal!");
        }

        powerLevel = clamp(powerLevel - 15, 0, 100);
        System.out.println("Power level is now " + powerLevel + ".");
    }

    public void recharge(int amount) {
        System.out.println(name + " takes time to recover and recharge.");
        powerLevel = clamp(powerLevel + amount, 0, 100);
        System.out.println("Power level recharged to " + powerLevel + ".");
    }

    public String toString() {
        return "Homelander{name='" + name + "', powerLevel=" + powerLevel
                + ", confidence=" + confidence + ", hasLaserVision=" + hasLaserVision + "}";
    }

    //Helper method to keep numbers within a range.
    private int clamp(int value, int min, int max) {
        if (value < min) return min;
        if (value > max) return max;
        return value;
    }
}