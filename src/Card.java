public class Card {
    
    // (1) Update the Card object class to record the value

    // (1A) Uno Card Fields
    private String color;
    private String value;

    // (1B) Uno Card Constructor
    public Card(String color, String value) {
        this.color = color;
        this.value = value;
    }

    // Get the color of the Card
    public String getColor() {
        return color;
    }

    // (1C) Get the value of the Card
    public String getValue() {
        return value;
    }

    // Set the color of the Card
    public void setColor(String newColor) {
        this.color = newColor;
    }

    // (1D) Set the value of the Card
    public void setValue(String newValue) {
        this.value = newValue;
    }
    
    // (1E) Print out Card fields
    public String toString() {
        return color + " " + value;
    }


}