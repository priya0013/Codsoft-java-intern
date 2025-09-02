import java.util.Scanner;

public class Task2{
    public static String calculategrade(double marks) {
        if (marks >= 90) {
            return "A+";
        }
        else if (marks >= 80) {
            return "A";
        }
        else if (marks >= 70) {
            return "B";
        }
        else if (marks >= 60){

         return "C";
        }
        else if (marks >= 50) {
            return "D";
        }
        else {
            return "F";
        }
    }
    public static String performance(double average) {
        if (average >= 90) 
        {
            return "Excellent. Keep it Up";
        }
        else if (average >= 80) {
            return "Very Good.";
        }
        else if (average >= 70) {
            return "Good.";
        }
        else if (average >= 60) {
            return "Average. Expecting More";
        }
        else {
            return "Needs Improvement.";
        
    }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();
        sc.nextLine(); 

        String[] subjectnames = new String[subjects];
        int[] marks = new int[subjects];

        int total = 0;
        int highestmark = -1, lowestmark = 101;
        String highestsubject = "", lowestsubject = "";
        for (int i = 0; i < subjects; i++) {
            System.out.print("Enter subject " + (i + 1) + " name: ");
            subjectnames[i] = sc.nextLine();

            int mark;
            while (true) {
                System.out.print("Enter marks for " + subjectnames[i] + " (0 to 100): ");
                mark = sc.nextInt();
                if (mark >= 0 && mark <= 100) break;
                System.out.println("Invalid marks! Please enter (0 to 100).");
            }

            marks[i] = mark;
            total += mark;

            if (mark > highestmark) {
                highestmark = mark;
                highestsubject = subjectnames[i];
            }
            if (mark < lowestmark) {
                lowestmark = mark;
                lowestsubject = subjectnames[i];
            }

            sc.nextLine();
        }
        double average = (double)total/subjects;
        String overallGrade = calculategrade(average);
        System.out.println("\n----------Result----------");
        System.out.println("Total Marks: " + total + " / " + (subjects*100));
        System.out.printf("Average Percentage: %.2f%%\n", average);
        System.out.println("Overall Grade: " + overallGrade);
        System.out.println("Performance Remark: " + performance(average));

        System.out.println("\n-----SubjectWise Grades-----");
        for (int i = 0; i < subjects; i++) {
            System.out.println(subjectnames[i] + ": " + marks[i] + " (" + calculategrade(marks[i]) + ")");
        }

        System.out.println("\nHighest Score: " + highestmark + " in " + highestsubject);
        System.out.println("Lowest Score: " + lowestmark + " in " + lowestsubject);

        sc.close();
    }
}
