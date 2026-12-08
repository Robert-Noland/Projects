public class Towers {
    // Solution to the Towers of Hanoi game.
    private int numDiscs; // Number of discs
    // Constructor calls the recursive method.
    public Towers(int n) {
        this.numDiscs = n;
        // Move discs from peg 1 to peg 3 using peg 2 as temporary storage.
        this.moveDiscs(this.numDiscs, 1, 3, 2);
    }
    // Displays each disc move using recursion.
    private void moveDiscs(int num, int fromPeg, int toPeg, int tempPeg) {
        if (num > 0) {
            // Move the smaller stack first.
            moveDiscs(num - 1, fromPeg, tempPeg, toPeg);
            System.out.println("Move a disc from peg " +
                    fromPeg + " to peg " + toPeg);
            moveDiscs(num - 1, tempPeg, toPeg, fromPeg);
        }
    }
}