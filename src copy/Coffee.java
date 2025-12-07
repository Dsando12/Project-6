/*
* Class: CMSC203
* Instructor: Gary Thai
* Description: one of the three subclasses that includes an option of an extra shot or
* extra syrup with added costs
* Due: 12/07/2025
 * Platform/compiler: IntelliJ IDEA CE
* I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 Print your Name here: David Sandoval
*/

public class Coffee extends Beverage {
    private boolean xtraShot;
    private boolean xtraSyrup;
    public static final double EXTRA_COST = 0.5;

    public Coffee(String name, Size size, boolean extraShot, boolean extraSyrup) {
        super(name, Type.COFFEE, size);
        this.xtraShot = extraShot;
        this.xtraSyrup = extraSyrup;
    }

    @Override
    public double calcPrice() {
        double price = addSizePrice();
        if(xtraShot) price += EXTRA_COST;
        if(xtraSyrup) price += EXTRA_COST;
        return price;
    }

    @Override
    public String toString() {
        return super.toString() + " Coffee [Extra Shot: " + xtraShot + ", Extra Syrup: " + xtraSyrup + "] Price: " + calcPrice();
    }

    @Override
    public boolean equals(Object obj) {
        if(!super.equals(obj)) return false;
        Coffee other = (Coffee) obj;
        return xtraShot == other.xtraShot && xtraSyrup == other.xtraSyrup;
    }
}
