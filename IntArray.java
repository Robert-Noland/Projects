import java.util.Arrays;
import java.util.Random;
public class IntArray {
    // Stores the length and the array of integers.
    private int length;
    private int myArray[];
    // Creates an array with the given number of elements.
    public IntArray(int l) {
        length = l;
        myArray = new int[length];
    }
    // Removes all elements from the array.
    public void clear() {
        length = 0;
        myArray = new int[0];
    }
    // Fills each element with a random number from 1 to 6.
    public void fillRand() {
        Random rand = new Random();
        for (int i = 0; i < length; i++) {
            myArray[i] = rand.nextInt(6) + 1;
        }
    }
    // Returns the value at the given index.
    public int get(int element) {
        return myArray[element];
    }
    // Changes the value at the given index.
    public void set(int element, int newValue) {
        myArray[element] = newValue;
    }
    // Returns the number of elements.
    public int size() {
        return length;
    }
    // Returns true if the array has no elements.
    public boolean isEmpty() {
        return length == 0;
    }
    // Sorts the array from smallest to largest.
    public void sort() {
        Arrays.sort(myArray);
    }
    // Returns the array values as a String.
    public String toString() {
        return Arrays.toString(myArray);
    }
}