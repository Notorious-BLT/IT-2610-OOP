public final class Course {
    private static long nextId = 1;
    private final long id;
    private String title;
    private final int capacity;
    private int enrolled;
    private boolean registrationOpen;

    public Course(String title) {
        this(title, 30);
    }

    public Course(String title, int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Seat capacity must be positive.");
        }
        setTitle(title);
        this.capacity = capacity;
        enrolled = 0;
        registrationOpen = true;
        id = nextId++;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public int getCapacity() { return capacity; }
    public int getEnrolled() { return enrolled; }
    public boolean isRegistrationOpen() { return registrationOpen; }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Course title is required.");
        }
        this.title = title.strip();
    }

    public void closeRegistration() {
        registrationOpen = false;
    }

    public boolean canEnroll() {
        return registrationOpen && enrolled < capacity;
    }

    public boolean enroll() {
        if (!canEnroll()) {
            return false;
        }
        enrolled++;
        return true;
    }

    public boolean withdraw() {
        if (enrolled == 0) {
            return false;
        }
        enrolled--;
        return true;
    }

    @Override
    public String toString() {
        return "#" + id + " " + title + " | seats " + enrolled + "/" + capacity
                + " | registration " + (registrationOpen ? "open" : "closed");
    }
}