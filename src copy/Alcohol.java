/*
* Class: CMSC203
* Instructor: Gary Thai
* Description:One of the three subclasses that has a discount on weekends and is
* restrictions to age
* Due: 12/07/2025
 * Platform/compiler: IntelliJ IDEA CE
* I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 Print your Name here: David Sandoval
*/

public class Alcohol extends Beverage {
    private boolean isWeekend;
    public static final double WEEKEND_COST = 0.6;

    public Alcohol(String name, Size size, boolean isWeekend) {
        super(name, Type.ALCOHOL, size);
        this.isWeekend = isWeekend;
    }

    @Override
    public double calcPrice() {
        double price = addSizePrice();
        if(isWeekend) price += WEEKEND_COST;
        return price;
    }

    @Override
    public String toString() {
        return super.toString() + " Alcohol [Weekend: " + isWeekend + "] Price: " + calcPrice();
    }

    @Override
    public boolean equals(Object obj) {
        if(!super.equals(obj)) return false;
        Alcohol other = (Alcohol) obj;
        return isWeekend == other.isWeekend;
    }
}
