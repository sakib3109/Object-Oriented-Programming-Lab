import java.util.Scanner;

public class CalculateCGPA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        
        int[] grades = new int[N];
        for (int i = 0; i < N; i++) {
            grades[i] = scanner.nextInt();
        }
        
        int totalGradePoints = 0;
        for (int grade : grades) {
            totalGradePoints += calculateGradePoints(grade);
        }
        
        double CGPA = (double) totalGradePoints / N;
        System.out.printf("%.2f\n", CGPA);
        
        scanner.close();
    }
    
    private static int calculateGradePoints(int grade) {
        if (grade >= 90 && grade <= 100) {
            return 10;
        } else if (grade >= 80 && grade < 90) {
            return 9;
        } else if (grade >= 70 && grade < 80) {
            return 8;
        } else if (grade >= 60 && grade < 70) {
            return 7;
        } else if (grade >= 50 && grade < 60) {
            return 6;
        } else if (grade >= 40 && grade < 50) {
            return 5;
        } else {
            return 0;
        }
    }
}
