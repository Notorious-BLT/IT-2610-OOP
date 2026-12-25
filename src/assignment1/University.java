public class University {
    private final Course[] courses;
    private int courseCount;

    public University(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Course capacity must be positive.");
        }
        courses = new Course[capacity];
        courseCount = 0;
    }

    public boolean add(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null.");
        }
        if (courseCount == courses.length || search(course.getId()) != null) {
            return false;
        }
        courses[courseCount] = course;
        courseCount++;
        return true;
    }

    public Course search(long id) {
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getId() == id) {
                return courses[i];
            }
        }
        return null;
    }

    public boolean remove(long id) {
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getId() == id) {
                for (int j = i; j < courseCount - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courseCount--;
                courses[courseCount] = null;
                return true;
            }
        }
        return false;
    }

    public int countAvailable() {
        int available = 0;
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].canEnroll()) {
                available++;
            }
        }
        return available;
    }

    public double averageEnrollment() {
        if (courseCount == 0) {
            return 0.0;
        }
        long total = 0;
        for (int i = 0; i < courseCount; i++) {
            total += courses[i].getEnrolled();
        }
        return (double) total / courseCount;
    }

    public void printAll() {
        if (courseCount == 0) {
            System.out.println("No courses.");
        }
        for (int i = 0; i < courseCount; i++) {
            System.out.println(courses[i]);
        }
    }
}