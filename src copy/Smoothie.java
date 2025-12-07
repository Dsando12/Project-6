/*
* Class: CMSC203
* Instructor: Gary Thai
* Description: One of the three subclasses that includes the number of fruits and
* a option of a protein scoop with added costs
* Due: 12/07/2025
 * Platform/compiler: IntelliJ IDEA CE
* I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 Print your Name here: David Sandoval
*/

public class Smoothie extends Beverage {
    private int numOfFruits;
    private boolean addProtein;
    public static final double FRUIT_COST = 0.5;
    public static final double PROTEIN_COST = 1.5;

    public Smoothie(String name, Size size, int numOfFruits, boolean addProtein) {
        super(name, Type.SMOOTHIE, size);
        this.numOfFruits = numOfFruits;
        this.addProtein = addProtein;
    }

    @Override
    public double calcPrice() {
        double price = addSizePrice() + (numOfFruits * FRUIT_COST);
        if(addProtein) price += PROTEIN_COST;
        return price;
    }

    @Override
    public String toString() {
        return super.toString() + " Smoothie [Fruits: " + numOfFruits + ", Protein: " + addProtein + "] Price: " + calcPrice();
    }

    @Override
    public boolean equals(Object obj) {
        if(!super.equals(obj)) return false;
        Smoothie other = (Smoothie) obj;
        return numOfFruits == other.numOfFruits && addProtein == other.addProtein;
    }
}
