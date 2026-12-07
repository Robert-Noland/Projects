package Tests;
import java.util.Scanner;
public class Tests {
    // Private data for the test scores.
    private double ave;
    private int count;
    private int score;
    public Tests() {
        ave = 0.0;
        count = 0;
        score = 0;
    }
    public double getAve() {
        return ave;
    }
    public int getCount() {
        return count;
    }
    public int getScore() {
        return score;
    }
    public void setScore(int newScore) {
        score = newScore;
    }
    public void getAverage() {
        Scanner scnr = new Scanner(System.in);
        double sum = 0.0;
        int numScores = 0;
        // Read the first score before starting the loop.
        System.out.println("Enter a test score (-1 to quit):");
        setScore(scnr.nextInt());
        // Keep adding scores until -1 is entered.
        while (getScore() != -1) {
            sum += getScore();
            numScores++;
            System.out.println("Enter a test score (-1 to quit):");
            setScore(scnr.nextInt());
        }
        // Calculate the average and save the count.
        count = numScores;
        ave = sum / count;
        scnr.close();
    }
    // Display the average to two decimal places.
    public String toString() {
        return "The average of the " + getCount() + " scores entered is "
                + String.format("%.2f", getAve()) + ".";
    }
}
