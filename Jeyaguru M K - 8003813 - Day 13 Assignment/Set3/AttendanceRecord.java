import java.util.Objects;

class Learner {
    private final String learnerId;
    private final String name;

    public Learner(String learnerId, String name) {
        this.learnerId = learnerId.strip().toUpperCase();
        this.name = name.strip();
    }

    public String getLearnerId() {
        return learnerId;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Learner)) return false;
        Learner learner = (Learner) o;
        return Objects.equals(learnerId, learner.learnerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(learnerId);
    }
}

class Course {
    private final String courseCode;
    private final String title;

    public Course(String courseCode, String title) {
        this.courseCode = courseCode.strip().toUpperCase();
        this.title = title.strip();
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course course = (Course) o;
        return Objects.equals(courseCode, course.courseCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseCode);
    }
}

public record AttendanceRecord(String learnerId, String learnerName, String date, char status) {
    public AttendanceRecord {
        learnerId = learnerId.strip().toUpperCase();
        learnerName = learnerName.strip();
        date = date.strip();
        status = Character.toUpperCase(status);
    }
}
