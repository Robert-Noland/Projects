public class Exam extends Assessment {
    // Stores the points per question and number missed.
    private int pointsEach;
    private int numMissed;
    // Calculates the points and exam score.
    public Exam(int questions, int missed) {
        pointsEach = 100 / questions;
        numMissed = missed;
        double examScore = (questions - missed) * 100.0 / questions;
        // Round the score and store it in Assessment.
        setScore((int) Math.round(examScore));
    }
    // Returns the points per question.
    public int getPointsEach() {
        return pointsEach;
    }
    // Returns the number of missed questions.
    public int getNumMissed() {
        return numMissed;
    }
}