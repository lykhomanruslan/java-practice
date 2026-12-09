package main;

import javax.swing.SwingUtilities;

public class ValentineCardGalleryApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            // TODO 1: Create card objects
            ValentineCard card1 = new ValentineCard("Someone");
            ValentineCard card2 = new FriendshipCard("A Friend");
            ValentineCard card3 = new GamerCard("Player 2");

            // TODO 2: Display cards
            // For each card:
            // 1. Call displayCard()
            // 2. Call setVisible(true)
            // 3. Set a screen location

            card1.displayCard();
            card1.setVisible(true);
            card1.setLocation(100, 100);

            card2.displayCard();
            card2.setVisible(true);
            card2.setLocation(550, 100);

            card3.displayCard();
            card3.setVisible(true);
            card3.setLocation(100, 450);

            // TODO 3: Polymorphism Demo
            System.out.println("=== Polymorphism Demo ===");

            // Create an array of ValentineCard and store card objects inside it
            ValentineCard[] cards = { card1, card2, card3 };

            for (ValentineCard card : cards) {
                System.out.println(card.getMessage());
            }
        });
    }
}
