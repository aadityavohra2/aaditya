public class Enrollment {
    private final int id;
    private final Student student;
    private final Course course;
    private EnrollmentStatus status;

    public Enrollment(int id, Student student, Course course) {
        this.id = id;
        this.student = student;
        this.course = course;
        this.status = EnrollmentStatus.ACTIVE;
    }

    public int getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Enrollment{id=" + id + ", studentId=" + student.getId()
                + ", courseId=" + course.getId() + ", status=" + status + "}";
    }
}
