import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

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

public class courseManagement {
    public static void main(String[] args) {
        // Creating courses
        Course Security = new Course("Security", true);
        Course AI = new Course("AI", true);
        Course Networking = new Course("Networking", true);
        Course Embedded_sysytem = new Course("Embedded_system",false);

        // Creating evaluation
        Evaluation SecurityEvaluation = new Evaluation(100, 100, 100);
        SecurityEvaluation.set_acquired_marks(90, 80, 70);
        Evaluation AIEvaluation = new Evaluation(100, 100, 100);
        AIEvaluation.set_acquired_marks(90, 80, 70);
        Evaluation NetworkingEvaluation = new Evaluation(100, 100, 100);
        NetworkingEvaluation.set_acquired_marks(90, 80, 70);


        // Creating students
        Student student1 = new Student("Sakib", 1, "sakib@example.com", SecurityEvaluation);
        Student student2 = new Student("Mehedi", 2, "mehedi@example.com",SecurityEvaluation);
        

        student1.enrollCourse(Security);
        student1.enrollCourse(AI);
        student1.enrollCourse(Networking);
        student1.enrollCourse(Embedded_sysytem);
        student2.enrollCourse(Security);
        student2.enrollCourse(AI);
        student2.enrollCourse(Networking);
        student2.enrollCourse(Embedded_sysytem);


        // Displaying student details
        student1.student_Details();
        System.out.println("Full GPA of " + student1.getName() + ": " + student1.calculateFullGPA());

        student2.student_Details();
        System.out.println("Full GPA of " + student2.getName() + ": " + student2.calculateFullGPA());

        // Calculating GPA for a list of students
        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);

        double classGPA = GradeCalculator.calculateGPA(students);
        System.out.println("Class GPA: " + classGPA);
        // Displaying rank list for a specific course
        List<Student> SecurityRankList = GradeCalculator.courseRankList(students, "Security");
        System.out.println("Security Rank List:");
        for (int i = 0; i < SecurityRankList.size(); i++) {
            System.out.println((i + 1) + ". " + SecurityRankList.get(i).getName());
        }
        List<Student> AIRankList = GradeCalculator.courseRankList(students, "Security");
        System.out.println("AI Rank List:");
        for (int i = 0; i < AIRankList.size(); i++) {
            System.out.println((i + 1) + ". " + AIRankList.get(i).getName());
        }
        List<Student> NetworkingRankList = GradeCalculator.courseRankList(students, "Security");
        System.out.println("Networking Rank List:");
        for (int i = 0; i < NetworkingRankList.size(); i++) {
            System.out.println((i + 1) + ". " + NetworkingRankList.get(i).getName());
        }
        /*List<Student> Embedded_systemRankList = GradeCalculator.courseRankList(students, "Security");
        System.out.println("Embedded_system Rank List:");
        for (int i = 0; i < Embedded_sysytemRankList.size(); i++) {
            System.out.println((i + 1) + ". " + Embedded_systemRankList.get(i).getName());
        }*/
    }
}
