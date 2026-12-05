import java.util.ArrayList;
import java.util.List;

public class CohortManagement {
    /*Create a cohort with:
Learners enrolled in the cohort
An instructor assigned to the cohort*/
    String id;
    CourseManagement course;
    InstructorManagement instructor;
    List<LearnerManagement> learners = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public CourseManagement getCourse() {
        return course;
    }

    public void setCourse(CourseManagement course) {
        this.course = course;
    }

    public InstructorManagement getInstructor() {
        return instructor;
    }

    public void setInstructor(InstructorManagement instructor) {
        this.instructor = instructor;
    }

    public List<LearnerManagement> getLearners() {
        return learners;
    }

    public void setLearners(List<LearnerManagement> learners) {
        this.learners = learners;
    }

    CohortManagement(String id, CourseManagement course, InstructorManagement instructor){
        this.id = id;
        this.course = course;
        this.instructor = instructor;
    }
}
