public class Card {
    
    // (1) Update the Card object class to record the value

    // (1A) Uno Card Fields
    private String color;


    // (1B) Uno Card Constructor
    public Card(String color) {
        this.color = color;

    }

    // Get the color of the Card
    public String getColor() {
        return color;
    }

    // (1C) Get the value of the Card



    // Set the color of the Card
    public void setColor(String newColor) {
        this.color = newColor;
    }

    // (1D) Set the value of the Card


    
    // (1E) Print out Card fields
    public String toString() {
        return color;
    }


}