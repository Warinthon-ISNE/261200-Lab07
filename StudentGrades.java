public class StudentGrades {
    public double calculateAverage(int[] scores) {
        if (scores == null) {
            throw new IllegalArgumentException("Scores array cannot be null.");
        }
        if (scores.length == 0) {
            throw new IllegalArgumentException("Scores array cannot be empty.");
        }

        int sum = 0;
        for(int i = 0; i < scores.length; i++) {
            int score = scores[i];
            if (score < 0) {
                throw new IllegalArgumentException("Score cannot be less than 0.");
            }
            if (score > 100) {
                throw new IllegalArgumentException("Score cannot be greater than 100.");
            }
            sum += score;
        }
        double average = (double) sum / scores.length;

        // modifying, significant failure if average < 40
        if (average < 40) {
            throw new FailedSignificantlyException(
                    "Student average is " + average + ", which is a significant failure."
            );
        }

        return average;
    }
}
