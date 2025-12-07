/*
* Class: CMSC203
* Instructor: Gary Thai
* Description: The abstract class that represents the beverages being sold to guests with
* names, types, sizes, and the calculated prices
* Due: 12/07/2025
 * Platform/compiler: IntelliJ IDEA CE
* I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 Print your Name here: David Sandoval
*/

public abstract class Beverage {
    private String name;
    private Type type;
    private Size size;

    public static final double BASE_PRICE = 2.0;
    public static final double SIZE_PRICE = 0.5;

    public Beverage(String name, Type type, Size size) {
        this.name = name;
        this.type = type;
        this.size = size;
    }

    public double addSizePrice() {
        switch(size) {
            case MEDIUM: return BASE_PRICE + SIZE_PRICE;
            case LARGE: return BASE_PRICE + 2 * SIZE_PRICE;
            default: return BASE_PRICE;
        }
    }

    public abstract double calcPrice();

    @Override
    public String toString() {
        return name + " (" + size + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Beverage)) return false;
        Beverage other = (Beverage) obj;
        return name.equals(other.name) && type == other.type && size == other.size;
    }

    public String getName() { return name; }
    public Type getType() { return type; }
    public Size getSize() { return size; }
    public void setName(String name) { this.name = name; }
    public void setType(Type type) { this.type = type; }
    public void setSize(Size size) { this.size = size; }
}
