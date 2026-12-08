import java.util.ArrayList;
public class Asn5 {
    public static void main(String[] args) {
        // Create a list of fruits and a list of numbers.
        ArrayList<String> fruits = new ArrayList<String>();
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        // Add four items to each list.
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Grape");
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        // Display the original lists using for-each loops.
        System.out.println("Original fruits:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
        System.out.println("Original numbers:");
        for (int number : numbers) {
            System.out.println(number);
        }
        // set() replaces an item and returns the old value.
        fruits.set(1, "Peach");
        numbers.set(1, 25);
        // remove() deletes an item at an index and returns it.
        fruits.remove(2);
        numbers.remove(2);
        // Display both lists again to show the changes.
        System.out.println("Updated fruits:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
        System.out.println("Updated numbers:");
        for (int number : numbers) {
            System.out.println(number);
        }
    }
}