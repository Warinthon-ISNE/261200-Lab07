import java.util.Scanner;

public class Lab07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentGrades studentGrades = new StudentGrades();

        try {
            System.out.print("Enter scores(50,60,70): ");
            String input = scanner.nextLine();

            // check for empty input
            if (input.isEmpty()) {
                System.out.println("Error: Scores array cannot be empty.");
                return; // exit early
            }

            // the string is split with " , "
            String[] parts = input.split(",");

            // convert string part into int[]
            int[] scores = new int[parts.length];
            for (int i = 0; i < parts.length; i++) {
                scores[i] = Integer.parseInt(parts[i].trim());
            }

            // calculate and display average
            double average = studentGrades.calculateAverage(scores);
            System.out.println("The average score is: " + average);


        } catch (NumberFormatException e) {
            System.out.println("Invalid input: Please enter a valid number for scores. " + e.getMessage());
        } catch (FailedSignificantlyException e) {
            System.out.println("Significant Failure: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Grade calculation process concluded.");
        }
    }
}