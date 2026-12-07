import java.util.Scanner;

public class Calc {
    // Private variables that store the two numbers.
    private double num1;
    private double num2;
    // Constructor sets both numbers to zero.
    public Calc() {
        num1 = 0.0;
        num2 = 0.0;
    }
    // Set methods store the numbers entered by the user.
    public void setNum1(double newNum1) {
        num1 = newNum1;
    }
    public void setNum2(double newNum2) {
        num2 = newNum2;
    }
    // Get methods return the stored numbers.
    public double getNum1() {
        return num1;
    }
    public double getNum2() {
        return num2;
    }
    // Keep asking until the user enters a valid number.
    public double readNumber(Scanner scan) {
        while (true) {
            if (scan.hasNextDouble()) {
                double number = scan.nextDouble();
                if (Double.isFinite(number)) {
                    return number;
                }
            } else {
                scan.next();
            }
            System.out.println("Invalid input. Please enter a number:");
        }
    }
    // Adds the two numbers.
    public double add() {
        return num1 + num2;
    }
    // Subtracts the second number from the first.
    public double subtract() {
        return num1 - num2;
    }
    // Multiplies the two numbers.
    public double multiply() {
        return num1 * num2;
    }
    // Divides the first number by the second.
    public double divide() {
        return num1 / num2;
    }
    // Returns both numbers as a String.
    public String toString() {
        return "Displaying private data fields using toString():\nNum1: "
                + num1 + "\nNum2: " + num2;
    }
}
