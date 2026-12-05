import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private final ArrayList<Course> courses = new ArrayList<>();

    public Course addCourse(int id, String name) {
        if (id <= 0) {
            throw new IllegalArgumentException("Course ID must be positive.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        if (findCourseOrNull(id) != null) {
            throw new IllegalArgumentException("Course ID " + id + " already exists.");
        }
        Course course = new Course(id, name.trim());
        courses.add(course);
        return course;
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public Course findCourseById(int id) {
        Course course = findCourseOrNull(id);
        if (course == null) {
            throw new EntityNotFoundException("Course ID " + id + " was not found.");
        }
        return course;
    }

    public void setCourseActive(int id, boolean active) {
        findCourseById(id).setActive(active);
    }

    private Course findCourseOrNull(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }
}
