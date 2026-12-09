package main;

public class SuperheroAbilitiesApp {

    public static void main(String[] args) {

        // Create at least one instance
        Homelander homelander = new Homelander("Homelander", 80, 60, true);

        // Show the created object
        System.out.println("=== Character Created ===");
        System.out.println(homelander);

        // Call all action methods
        System.out.println("\n=== Actions ===");
        homelander.heroLanding();
        homelander.useLaserVision();
        homelander.recharge(20);

        // Show final state
        System.out.println("\n=== Final State ===");
        System.out.println(homelander);
    }
}