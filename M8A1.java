package M8A1;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class M8A1 {
    public static void main(String[] args) {
        String inputFile = "Java Projects/M8A1/pay.csv";
        String outputFile = "Java Projects/M8A1/output.csv";
        try {
            // Open the input file and create the output file.
            Scanner scan = new Scanner(new File(inputFile));
            FileWriter writer = new FileWriter(outputFile);
            scan.nextLine(); // Skip the header in the input file.
            writer.write("EmpID,Rate,Hours,Weekly Pay\n");
            while (scan.hasNextLine()) {
                // Split each line and convert the rate and hours to numbers.
                String line = scan.nextLine();
                String[] data = line.split(",");
                String empID = data[0];
                double rate = Double.parseDouble(data[1]);
                double hours = Double.parseDouble(data[2]);
                double weeklyPay;
                // Hours over 40 are paid at one and a half times the rate.
                if (hours > 40) {
                    weeklyPay = 40 * rate + (hours - 40) * rate * 1.5;
                } else {
                    weeklyPay = hours * rate;
                }
                // Format the pay and write the employee's data to the file.
                String pay = String.format("$%.2f", weeklyPay);
                String outputLine = empID + "," + rate + "," + hours + "," + pay;
                writer.write(outputLine + "\n");
            }
            scan.close();
            writer.close();
        } catch (IOException e) {
            System.out.println("Error reading or writing the file.");
        }
    }
}