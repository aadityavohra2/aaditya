import java.util.NoSuchElementException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private final Scanner scanner;
    private final StudentService studentService = new StudentService();
    private final CourseService courseService = new CourseService();
    private final EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    private Main(Scanner scanner) {
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        Main application = new Main(new Scanner(System.in));
        application.run();
    }

    private void run() {
        System.out.println("Learner Management System");
        while (true) {
            displayMenu();
            final int option;
            try {
                option = readInt("Choose an option: ");
            } catch (NoSuchElementException endOfInput) {
                System.out.println("\nGoodbye.");
                return;
            }

            try {
                switch (option) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        displayStudents();
                        break;
                    case 3:
                        displayStudent(studentService.findStudentById(
                                readInt("Student ID: ")));
                        break;
                    case 4:
                        studentService.deactivateStudent(readInt("Student ID: "));
                        System.out.println("Student deactivated.");
                        break;
                    case 5:
                        addCourse();
                        break;
                    case 6:
                        displayCourses();
                        break;
                    case 7:
                        setCourseActive(true);
                        break;
                    case 8:
                        setCourseActive(false);
                        break;
                    case 9:
                        enrollStudent();
                        break;
                    case 10:
                        displayStudentEnrollments();
                        break;
                    case 11:
                        updateEnrollmentStatus(EnrollmentStatus.COMPLETED);
                        break;
                    case 12:
                        updateEnrollmentStatus(EnrollmentStatus.CANCELLED);
                        break;
                    case 0:
                        System.out.println("Goodbye.");
                        return;
                    default:
                        System.out.println("Option not found. Please choose a listed option.");
                }
            } catch (NoSuchElementException endOfInput) {
                System.out.println("\nGoodbye.");
                return;
            } catch (EntityNotFoundException | IllegalArgumentException exception) {
                System.out.println("Unable to complete operation: " + exception.getMessage());
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Deactivate student");
        System.out.println("5. Add course");
        System.out.println("6. View all courses");
        System.out.println("7. Activate course");
        System.out.println("8. Deactivate course");
        System.out.println("9. Enroll student in course");
        System.out.println("10. View a student's enrollments");
        System.out.println("11. Mark enrollment completed");
        System.out.println("12. Cancel enrollment");
        System.out.println("0. Exit");
    }

    private void addStudent() {
        int id = readInt("Student ID: ");
        String name = readText("Student name: ");
        studentService.addStudent(id, name);
        System.out.println("Student added.");
    }

    private void displayStudents() {
        if (studentService.getAllStudents().isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student student : studentService.getAllStudents()) {
            displayStudent(student);
        }
    }

    private void displayStudent(Student student) {
        System.out.println(student);
    }

    private void addCourse() {
        int id = readInt("Course ID: ");
        String name = readText("Course name: ");
        courseService.addCourse(id, name);
        System.out.println("Course added.");
    }

    private void displayCourses() {
        if (courseService.getAllCourses().isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        for (Course course : courseService.getAllCourses()) {
            System.out.println(course);
        }
    }

    private void setCourseActive(boolean active) {
        courseService.setCourseActive(readInt("Course ID: "), active);
        System.out.println(active ? "Course activated." : "Course deactivated.");
    }

    private void enrollStudent() {
        int studentId = readInt("Student ID: ");
        int courseId = readInt("Course ID: ");
        Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
        System.out.println("Enrollment created: " + enrollment);
    }

    private void displayStudentEnrollments() {
        int studentId = readInt("Student ID: ");
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsForStudent(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for student ID " + studentId + ".");
            return;
        }
        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment);
        }
    }

    private void updateEnrollmentStatus(EnrollmentStatus status) {
        int enrollmentId = readInt("Enrollment ID: ");
        enrollmentService.updateStatus(enrollmentId, status);
        System.out.println("Enrollment marked as " + status.name().toLowerCase() + ".");
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                throw new NoSuchElementException("Input has ended.");
            }
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                throw new NoSuchElementException("Input has ended.");
            }
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This value cannot be empty.");
        }
    }
}
