import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    private final ArrayList<Enrollment> enrollments = new ArrayList<>();
    private final StudentService studentService;
    private final CourseService courseService;
    private int nextEnrollmentId = 1;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public Enrollment enrollStudent(int studentId, int courseId) {
        Student student = studentService.findStudentById(studentId);
        Course course = courseService.findCourseById(courseId);
        if (!student.isActive()) {
            throw new IllegalArgumentException("Student ID " + studentId + " is inactive.");
        }
        if (!course.isActive()) {
            throw new IllegalArgumentException("Course ID " + courseId + " is inactive.");
        }
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudent().getId() == studentId
                    && enrollment.getCourse().getId() == courseId
                    && enrollment.getStatus() == EnrollmentStatus.ACTIVE) {
                throw new IllegalArgumentException(
                        "Student is already enrolled in this course.");
            }
        }
        Enrollment enrollment = new Enrollment(nextEnrollmentId++, student, course);
        enrollments.add(enrollment);
        return enrollment;
    }

    public List<Enrollment> getEnrollmentsForStudent(int studentId) {
        Student student = studentService.findStudentById(studentId);
        ArrayList<Enrollment> result = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudent().getId() == student.getId()) {
                result.add(enrollment);
            }
        }
        return result;
    }

    public void updateStatus(int enrollmentId, EnrollmentStatus status) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == enrollmentId) {
                if (enrollment.getStatus() != EnrollmentStatus.ACTIVE) {
                    throw new IllegalArgumentException(
                            "Only an active enrollment can be completed or cancelled.");
                }
                enrollment.setStatus(status);
                return;
            }
        }
        throw new EntityNotFoundException("Enrollment ID " + enrollmentId + " was not found.");
    }
}
