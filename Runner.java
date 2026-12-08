import javax.swing.JOptionPane;
public class Runner {
    public static void main(String[] args) {
        String input; // Holds the user's input.
        int questions; // Number of questions.
        int missed; // Number of questions missed.
        try {
            // Get the number of questions and convert it to an integer.
            input = JOptionPane.showInputDialog("How many questions are on the exam?");
            questions = Integer.parseInt(input);
            // Get the number of questions missed.
            input = JOptionPane.showInputDialog("How many questions did the student miss?");
            missed = Integer.parseInt(input);
            // Create an Exam object and display the results.
            Exam exam = new Exam(questions, missed);
            String message = "Each question counts " + exam.getPointsEach();
            message += " points.\nThe exam score is " + exam.getScore();
            message += "\nThe exam grade is " + exam.getGrade();
            JOptionPane.showMessageDialog(null, message);
        } catch (NumberFormatException e) {
            // Handles invalid input or pressing Cancel.
            JOptionPane.showMessageDialog(null, "Invalid input. Please enter a whole number.");
        } catch (ArithmeticException e) {
            // Handles division by zero when there are no questions.
            JOptionPane.showMessageDialog(null, "The number of questions cannot be zero.");
        }
        System.exit(0);
    }
}
