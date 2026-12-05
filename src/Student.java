public class Student {
    private final int id;
    private final String name;
    private boolean active;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.active = true;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', active=" + active + "}";
    }
}
