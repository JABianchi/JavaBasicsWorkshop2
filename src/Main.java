public class Main {

    public static void main(String[] args) {

        // (2A) Construct Card objects
        Card greenSix = new Card("Green");

        
        // (2B) Print out the initial cards using the toString() method
        System.out.println("Card 1: " + greenSix);

        
        // (2C) Get the color of a Card
        System.out.println("The color of Card 1 is: " + greenSix.getColor());

        
        // (2D) Set the color of a Wild card to Blue


        // (3B) Test out the card matching method
        Card topCard = greenSix;
        Card playedCard = null; //<-- edit this to test a different card
        System.out.println("Can I play " + playedCard + " on top of " + topCard + "?  " + checkMatch(topCard, playedCard));

    }


    // (3A) WriteChecks if Card is allowed to be played if:
    //      * the color matches the top card,
    //      * the value matches the top card, OR
    //      * any Wild card can always be played
    public static boolean checkMatch(Card topCard, Card playedCard) {





        return false; //<--edit this after writing the method/function
    }
}