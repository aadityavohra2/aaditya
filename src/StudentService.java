import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private final ArrayList<Student> students = new ArrayList<>();

    public Student addStudent(int id, String name) {
        validateNewEntity(id, name, "Student");
        if (findStudentOrNull(id) != null) {
            throw new IllegalArgumentException("Student ID " + id + " already exists.");
        }
        Student student = new Student(id, name.trim());
        students.add(student);
        return student;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Student findStudentById(int id) {
        Student student = findStudentOrNull(id);
        if (student == null) {
            throw new EntityNotFoundException("Student ID " + id + " was not found.");
        }
        return student;
    }

    public void deactivateStudent(int id) {
        findStudentById(id).setActive(false);
    }

    private Student findStudentOrNull(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    private static void validateNewEntity(int id, String name, String entityType) {
        if (id <= 0) {
            throw new IllegalArgumentException(entityType + " ID must be positive.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(entityType + " name cannot be empty.");
        }
    }
}
