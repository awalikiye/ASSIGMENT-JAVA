public class Score {
    public static void executeGradereport(double score) {
        // Step 1 validate the score
        if (!validateScore(score)) {
            System.out.printl("Invalid score");
            return;
            }
        
        }
        // Step 2 Calculate the grade
        char grade = calculateLetterGrade(score);
        
        // Step 3 display performance message
        displayPerformanceMessage(grade);
        

        }

    