import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

class Student {
    private String name;
    private int roll;
    private String email;
    private List<Course> courses;
    private Evaluation evaluation;

    public Student(String name, int roll, String email, Evaluation evaluation) {
        this.name = name;
        this.roll = roll;
        this.email = email;
        this.courses = new ArrayList<>();
        this.evaluation = new Evaluation(evaluation);
    }

    public Student(String name, int roll, String email) {
        this(name, roll, email, new Evaluation());
    }

    public void enrollCourse(Course course) {
        courses.add(course);
    }

    public void enrollCourse(Course course1, Course course2, Course course3, Course course4) {

        courses.add(course1);
        courses.add(course2);
        courses.add(course3);
        courses.add(course4);
    }

    public List<Course> getCourses() {
        return courses;
    }

    public String getName() {
        return name;
    }

    public int getRoll() {
        return roll;
    }

    public String getEmail() {
        return email;
    }

    public Evaluation getEvaluation() {
        return evaluation;
    }

    public void setEvaluation(Evaluation evaluation) {
        this.evaluation = new Evaluation(evaluation);
    }

    public double getCourseMarks(String courseName) {
        for (Course course : courses) {
            if (course.getName().equals(courseName)) {
                return evaluation.getTotalAcquiredMarks();
            }
        }
        return 0; // Course not available
    }

    public double calculateFullGPA() {
        double totalCredits = 0;
        double totalWeightedGrade = 0;

        for (Course course : courses) {
            double courseGrade = GradeCalculator.calculateGrade(evaluation);
            totalWeightedGrade += courseGrade * course.getCredits();
            totalCredits += course.getCredits();
        }

        if (totalCredits == 0) {
            return 0; // Avoid division by zero
        }

        return totalWeightedGrade / totalCredits;
    }

    public double getCourseGrade(String courseName) {
        for (Course course : courses) {
            if (course.getName().equals(courseName)) {
                return GradeCalculator.calculateGrade(evaluation);
            }
        }
        return 0; // Default value if course not found
    }

    public int totalmarks() {
        return evaluation.getTotalMarks();
    }

    public int acquiredtotalmarks() {
        return evaluation.getTotalAcquiredMarks();
    }

    public void student_Details() {
        System.out.println("Name: " + this.name + " Roll: " + this.roll + " email: " + this.email);
        if (this.evaluation != null) {
            System.out.println("Evaluation Full marks: " + totalmarks()
                    + " Full Midterm Marks: " + this.evaluation.getFullMidtermMarks()
                    + " Full Regular Marks: " + this.evaluation.getFullRegularMarks()
                    + " Full Final Marks: " + this.evaluation.getFullFinalMarks());
            System.out.println("Evaluation Acquired marks: " + acquiredtotalmarks()
                    + " Acquired Midterm Marks: " + this.evaluation.getAcquiredMidtermMarks()
                    + " Acquired Regular Marks: " + this.evaluation.getAcquiredRegularMarks()
                    + " Acquired Final Marks: " + this.evaluation.getAcquiredFinalMarks());
        } else {
            System.out.println("Evaluation marks: N/A");
        }
        if (this.courses != null) {
            for (Course co : this.getCourses()) {
                System.out.print(co.getName() + " " + co.getCredits() + " ");
            }
            System.out.println();
        } else {
            System.out.println("Still course not added");
        }
    }
}

class Course {
    private String name;
    private double credits;
    private boolean isMajor;
    public Course(String name, boolean isMajor) {
        this.name = name;
        this.isMajor = isMajor;
        this.credits = isMajor ? 3.0 : 1.5;
    }

    public String getName() {
        return name;
    }

    public double getCredits() {
        return credits;
    }

    public boolean isMajor() {
        return isMajor;
    }
}

class Evaluation {
    private int fullMidtermMarks;
    private int fullRegularMarks;
    private int fullFinalMarks;
    private int acquiredMidtermMarks;
    private int acquiredRegularMarks;
    private int acquiredFinalMarks;

    public Evaluation() {
        this.fullMidtermMarks = 0;
        this.fullRegularMarks = 0;
        this.fullFinalMarks = 0;
        this.acquiredFinalMarks = 0;
        this.acquiredMidtermMarks = 0;
        this.acquiredRegularMarks = 0;
    }

    public Evaluation(Evaluation evaluation) {
        this.fullFinalMarks = evaluation.fullFinalMarks;
        this.fullMidtermMarks = evaluation.fullMidtermMarks;
        this.fullRegularMarks = evaluation.fullRegularMarks;
    }

    public Evaluation(int fullMidtermMarks, int fullRegularMarks, int fullFinalMarks) {
        this.fullMidtermMarks = fullMidtermMarks;
        this.fullRegularMarks = fullRegularMarks;
        this.fullFinalMarks = fullFinalMarks;
        this.acquiredFinalMarks = 0;
        this.acquiredMidtermMarks = 0;
        this.acquiredRegularMarks = 0;
    }

    public void setfullmarks(int fullMidtermMarks, int fullRegularMarks, int fullFinalMarks) {
        this.fullMidtermMarks = fullMidtermMarks;
        this.fullRegularMarks = fullRegularMarks;
        this.fullFinalMarks = fullFinalMarks;
    }

    public int getFullMidtermMarks() {
        return fullMidtermMarks;
    }

    public int getFullRegularMarks() {
        return fullRegularMarks;
    }

    public int getFullFinalMarks() {
        return fullFinalMarks;
    }

    public int getAcquiredMidtermMarks() {
        return acquiredMidtermMarks;
    }

    public void set_acquired_marks(int acquiredMidtermMarks, int acquiredRegularMarks, int acquiredFinalMarks) {
        this.acquiredFinalMarks = acquiredFinalMarks;
        this.acquiredMidtermMarks = acquiredMidtermMarks;
        this.acquiredRegularMarks = acquiredRegularMarks;
    }

    public void setAcquiredMidtermMarks(int acquiredMidtermMarks) {
        this.acquiredMidtermMarks = acquiredMidtermMarks;
    }

    public int getAcquiredRegularMarks() {
        return acquiredRegularMarks;
    }

    public void setAcquiredRegularMarks(int acquiredRegularMarks) {
        this.acquiredRegularMarks = acquiredRegularMarks;
    }

    public int getAcquiredFinalMarks() {
        return acquiredFinalMarks;
    }

    public void setAcquiredFinalMarks(int acquiredFinalMarks) {
        this.acquiredFinalMarks = acquiredFinalMarks;
    }

    public int getTotalMarks() {
        return fullMidtermMarks + fullRegularMarks + fullFinalMarks;
    }

    public int getTotalAcquiredMarks() {
        return this.acquiredFinalMarks + acquiredMidtermMarks + acquiredRegularMarks;
    }

    public boolean isValid() {
        return getTotalMarks() == 100;
    }
}

class GradeCalculator {
    public static double calculateGrade(Evaluation evaluation) {
        if (!evaluation.isValid()) {
            System.out.println("Total marks for evaluation must be 100.");
        }
        int totalMarks = evaluation.getTotalMarks();
        double acquiredMarks = evaluation.getTotalAcquiredMarks();
        double percentage = (acquiredMarks / totalMarks) * 100;
        if (percentage >= 90) {
            return 4.0; // A
        } else if (percentage >= 80) {
            return 3.5; // B+
        } else if (percentage >= 70) {
            return 3.0; // B
        } else if (percentage >= 60) {
            return 2.5; // C+
        } else if (percentage >= 50) {
            return 2.0; // C
        } else if (percentage >= 40) {
            return 1.5; // D
        } else {
            return 0.0; // F
        }
    }
    public static double calculateGPA(List<Student> students) {
        double totalCredits = 0;
        double totalWeightedGrade = 0;
        for (Student student : students) {
            for (Course course : student.getCourses()) {
                totalCredits += course.getCredits();
                totalWeightedGrade += calculateGrade(student.getEvaluation()) * course.getCredits();
            }
        }
        return totalWeightedGrade / totalCredits;
    }

    public static List<Student> courseRankList(List<Student> students, String courseName) {
        List<Student> courseStudents = new ArrayList<>();
        for (Student student : students) {
            for (Course course : student.getCourses()) {
                if (course.getName().equals(courseName)) {
                    courseStudents.add(student);
                    break;
                }
            }
        }
        courseStudents.sort(Comparator.comparingDouble(s -> s.getCourseGrade(courseName)));
        return courseStudents;
    }

}

public class Studentevalution {
    public static void main(String[] args) {
        List<Student> students = generateStudents(20);
        assignCourses(students);
        assignEvaluationMetrics(students);
        
        // 8. Print comprehensive list for a particular course
        printCourseComprehensiveList(students, "ArtificialIntelligence");
        
        // 9. Calculate grades for each student for each course
        calculateGrades(students);
        
        // 10. Calculate total grade for each student
        calculateTotalGrade(students);
        
        // 11. Print students as per their total grade in descending order
        printStudentsByTotalGrade(students);
        
        // 12. Print course-based ranking in descending order
        printCourseRanking(students, "ArtificialIntelligence");
    }
    
    // Function to generate random students
    public static List<Student> generateStudents(int numStudents) {
        List<Student> students = new ArrayList<>();
        for (int i = 1; i <= numStudents; i++) {
            String name = "Student" + i;
            int roll = i;
            String email = "student" + i + "@example.com";
            students.add(new Student(name, roll, email));
        }
        return students;
    }
    
    // Function to assign courses randomly to each student
    public static void assignCourses(List<Student> students) {
        List<String> courseNames = Arrays.asList("ArtificialIntelligence", "Security", "OperationResearch", "Networking", "EmbeddedSystems");
        Random rand = new Random();
        for (Student student : students) {
            Collections.shuffle(courseNames);
            student.enrollCourse(new Course(courseNames.get(0), true), 
                                 new Course(courseNames.get(1), true), 
                                 new Course(courseNames.get(2), true), 
                                 new Course(courseNames.get(3), false));
        }
    }
    
    // Function to assign evaluation metrics for each course for each student
    public static void assignEvaluationMetrics(List<Student> students) {
        Random rand = new Random();
        for (Student student : students) {
            for (Course course : student.getCourses()) {
                Evaluation evaluation = new Evaluation();
                evaluation.set_acquired_marks(rand.nextInt(100), rand.nextInt(100), rand.nextInt(100));
                course.setEvaluation(evaluation);
            }
        }
    }
    
    // Function to print comprehensive list for a particular course
    public static void printCourseComprehensiveList(List<Student> students, String courseName) {
        System.out.println("Comprehensive list for course: " + courseName);
        for (Student student : students) {
            for (Course course : student.getCourses()) {
                if (course.getName().equals(courseName)) {
                    student.student_Details();
                    break;
                }
            }
        }
    }
    
    // Function to calculate grades for each student for each course
    public static void calculateGrades(List<Student> students) {
        for (Student student : students) {
            for (Course course : student.getCourses()) {
                double grade = GradeCalculator.calculateGrade(course.getEvaluation());
                System.out.println("Grade for " + student.getName() + " in " + course.getName() + ": " + grade);
            }
        }
    }
    
    // Function to calculate total grade for each student
    public static void calculateTotalGrade(List<Student> students) {
        for (Student student : students) {
            double totalGPA = student.calculateFullGPA();
            System.out.println("Total GPA for " + student.getName() + ": " + totalGPA);
        }
    }
    
    // Function to print students as per their total grade in descending order
    public static void printStudentsByTotalGrade(List<Student> students) {
        students.sort((s1, s2) -> Double.compare(s2.calculateFullGPA(), s1.calculateFullGPA()));
        System.out.println("Students sorted by total grade (descending order):");
        for (Student student : students) {
            System.out.println(student.getName() + ": " + student.calculateFullGPA());
        }
    }
    
    // Function to print course-based ranking in descending order
    public static void printCourseRanking(List<Student> students, String courseName) {
        List<Student> courseStudents = GradeCalculator.courseRankList(students, courseName);
        System.out.println("Course-based ranking for " + courseName + " (descending order):");
        for (Student student : courseStudents) {
            System.out.println(student.getName() + ": " + student.getCourseGrade(courseName));
        }
    }
}



