public class CourseTest {
    private static int failures = 0;

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
        if (!ok) {
            failures++;
        }
    }

    public static void main(String[] args) {
        University u = new University(2);
        Course a = new Course(" Java ", 1);
        Course b = new Course("Math");
        Course c = new Course("Art");

        System.out.println("NORMAL");
        check("Trim title and assign default seats", a.getTitle().equals("Java")
                && b.getCapacity() == 30);
        check("Sequential IDs", b.getId() == a.getId() + 1);
        check("Add and find by ID", u.add(a) && u.search(a.getId()) == a);
        check("Reject duplicate with space left", !u.add(a));
        check("Add a second course", u.add(b));
        check("Enroll one student", a.enroll() && a.getEnrolled() == 1);
        check("Fractional average", u.averageEnrollment() == 0.5);
        check("Only Math has space", u.countAvailable() == 1 && b.canEnroll());

        System.out.println("\nBOUNDARY");
        check("Full catalogue rejects Art", !u.add(c));
        check("Last seat taken", !a.enroll() && a.getEnrolled() == 1);
        check("Withdraw down to zero", a.withdraw() && !a.withdraw()
                && a.getEnrolled() == 0);
        a.closeRegistration();
        check("Closed course rejects enrollment", !a.enroll());
        check("Remove first and retain second", u.remove(a.getId())
                && u.search(b.getId()) == b && u.search(a.getId()) == null);
        check("Reuse freed slot", u.add(c) && u.search(c.getId()) == c);
        check("Remove both courses", u.remove(c.getId()) && u.remove(b.getId()));
        check("Empty search and removal", u.search(a.getId()) == null && !u.remove(a.getId()));
        check("Empty statistics", u.countAvailable() == 0 && u.averageEnrollment() == 0.0);

        System.out.println("\nINVALID");
        try {
            new Course("Test", 0);
            check("Zero seats", false);
        } catch (IllegalArgumentException e) {
            check("Zero seats", true);
        }
        try {
            b.setTitle("  ");
            check("Blank title leaves original intact", false);
        } catch (IllegalArgumentException e) {
            check("Blank title leaves original intact", b.getTitle().equals("Math"));
        }
        try {
            new University(-1);
            check("Negative catalogue size", false);
        } catch (IllegalArgumentException e) {
            check("Negative catalogue size", true);
        }
        try {
            u.add(null);
            check("Null course", false);
        } catch (IllegalArgumentException e) {
            check("Null course", true);
        }
        System.out.println("\nFailures: " + failures);
        if (failures > 0) {
            throw new AssertionError("Some checks failed");
        }
    }
}