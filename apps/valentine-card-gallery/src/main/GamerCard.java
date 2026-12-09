package main;

import java.awt.*;

public class GamerCard extends ValentineCard {

    // Extra variable
    private String powerUp;

    // Constructor
    public GamerCard(String recipient) {
        super(recipient);

        // Set card color
        this.cardColor = new Color(255, 245, 200); // warm pastel gold
        getContentPane().setBackground(cardColor);

        this.powerUp = "confidence";
    }

    @Override
    public String getMessage() {
        return "<font size='6'><b>Be my Player 2!</b></font><br>" +
                "Thanks for being the teammate who gives me +1 " + powerUp + ".";
    }

    @Override
    public String getDecoration() {
        return "🎮 💖 🕹️";
    }
}
