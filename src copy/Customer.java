/*
* Class: CMSC203
* Instructor: Gary Thai
* Description: represents the guest that fills out their name, age, and order
* Due: 12/07/2025
 * Platform/compiler: IntelliJ IDEA CE
* I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 Print your Name here: David Sandoval
*/

public class Customer {
    private String name;
    private int age;

    public Customer(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Customer(Customer other) {
        this.name = other.name;
        this.age = other.age;
    }

    @Override
    public String toString() {
        return name + " (Age: " + age + ")";
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
}
