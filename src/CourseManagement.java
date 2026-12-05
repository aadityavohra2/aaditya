enum CourseMode {
    ONLINE, OFFLINE
}
enum Specialization{
    NODE_JS,JAVA
}
public class CourseManagement {
       /* 1. Course Management
    Create a course with attributes specifying:
    Type: online or offline
    Course specialization: Node.js or Java*/
    CourseMode mode;
    Specialization specialization;

    public CourseMode getMode() {
        return mode;
    }

    public void setMode(CourseMode mode) {
        this.mode = mode;
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Specialization specialization) {
        this.specialization = specialization;
    }

    CourseManagement(CourseMode mode, Specialization specialization){
        this.mode=mode;
        this.specialization=specialization;
    }



}
