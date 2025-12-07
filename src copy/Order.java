/*
* Class: CMSC203
* Instructor: Gary Thai
* Description: The order of the customer with the time, day, the list of beverages
* and calculates the order as a total
* Due: 12/07/2025
 * Platform/compiler: IntelliJ IDEA CE
* I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 Print your Name here: David Sandoval
*/

import java.util.ArrayList;
import java.util.Random;

public class Order implements Comparable<Order>, OrderInterface {
    private int orderNumber;
    private int orderTime;
    private Day orderDay;
    private Customer customer;
    private ArrayList<Beverage> beverages;


    public Order(int orderTime, Day orderDay, Customer customer) {
        this.orderNumber = generateRandomNumber();  // generate order number automatically
        this.orderTime = orderTime;
        this.orderDay = orderDay;
        this.customer = new Customer(customer); // deep copy
        beverages = new ArrayList<>();
    }


    public Order(int orderNumber) {
        this.orderNumber = orderNumber;
        beverages = new ArrayList<>();
    }

    private int generateRandomNumber() {
        return 10000 + new Random().nextInt(80001); // random between 10000-90000
    }



    @Override
    public boolean isWeekend() {
        return orderDay == Day.SATURDAY || orderDay == Day.SUNDAY;
    }

    @Override
    public Beverage getBeverage(int itemNo) {
        if(itemNo < 0 || itemNo >= beverages.size()) return null;
        return beverages.get(itemNo); // shallow copy
    }

    @Override
    public void addNewBeverage(String bevName, Size size, boolean extraShot, boolean extraSyrup) {
        beverages.add(new Coffee(bevName, size, extraShot, extraSyrup));
    }

    @Override
    public void addNewBeverage(String bevName, Size size) {
        beverages.add(new Alcohol(bevName, size, isWeekend()));
    }

    @Override
    public void addNewBeverage(String bevName, Size size, int numOfFruits, boolean addProtein) {
        beverages.add(new Smoothie(bevName, size, numOfFruits, addProtein));
    }

    @Override
    public double calcOrderTotal() {
        double total = 0;
        for(Beverage b : beverages) total += b.calcPrice();
        return total;
    }

    @Override
    public int findNumOfBeveType(Type type) {
        int count = 0;
        for(Beverage b : beverages) {
            if(b.getType() == type) count++;
        }
        return count;
    }


    @Override
    public int compareTo(Order other) {
        return Integer.compare(this.orderNumber, other.orderNumber);
    }


    public Customer getCustomer() {
        return new Customer(customer); // deep copy
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public int getOrderTime() {
        return orderTime;
    }

    public Day getOrderDay() {
        return orderDay;
    }


    public ArrayList<Beverage> getBeverages() {
        return new ArrayList<>(beverages); // return a shallow copy
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order #: ").append(orderNumber)
                .append(" Time: ").append(orderTime)
                .append(" Day: ").append(orderDay)
                .append(" Customer: ").append(customer).append("\n");
        for(Beverage b : beverages) sb.append("  ").append(b).append("\n");
        sb.append("Total Price: ").append(calcOrderTotal());
        return sb.toString();
    }
}
