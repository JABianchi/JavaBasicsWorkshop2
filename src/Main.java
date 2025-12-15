/**
 * The main class to demonstrate the Card object usage.
 */
public class Main {

    public static void main(String[] args) {

        // 1. Construct Card objects
        Card greenSix = new Card("Green", "6");
        Card greenSeven = new Card("Green", "7");
        Card blueEight = new Card("Red", "8");
        Card wildCard = new Card("Wild", "Wild Draw Four");
        
        // 2. Print out the initial cards using the toString() method
        System.out.println("Card 1: " + greenSix);
        System.out.println("Card 2: " + greenSeven);
        System.out.println("Card 3: " + blueEight);
        System.out.println("Card 4: " + wildCard);
        
        // 3. Get the color of a Card
        System.out.println("The color of Card 1 is: " + greenSix.getColor());
        System.out.println("Current Wild Card state: " + wildCard.getColor());
        
        // 4. Set the color of a Wild card to Blue
        wildCard.setColor("Blue"); 
        System.out.println("Wild Card is now set to: " + wildCard.getColor());


        // 5. Test out the card matching method
        Card topCard = greenSix;
        Card playedCard = greenSeven;
        System.out.println("Can I play " + playedCard + " on top of " + topCard + "?  " + checkMatch(topCard, playedCard));

    }

    // Checks if Card is allowed to be played if:
    // (A) the color matches the top card,
    // (B) the value matches the top card, OR
    // (C) any Wild card can always be played
    public static boolean checkMatch(Card topCard, Card playedCard) {

        boolean colorMatches = topCard.getColor().equals(playedCard.getColor());
        boolean valueMatches = topCard.getValue().equals(playedCard.getValue());
        boolean isWild = playedCard.getColor().equals("Wild");

        return colorMatches || valueMatches || isWild;
    }
}