package main;

import java.awt.*;

public class FriendshipCard extends ValentineCard {

    // Constructor
    public FriendshipCard(String recipient) {
        super(recipient);

        // Set card color
        this.cardColor = new Color(195, 235, 255); // soft sky blue
        getContentPane().setBackground(cardColor);
    }

    @Override
    public String getMessage() {
        return "Happy Ystävänpäivä!<br>" +
                "Thanks for being the kind of friend who makes life lighter.";
    }

    @Override
    public String getDecoration() {
        return "🤝 💙 ✨";
    }
}
