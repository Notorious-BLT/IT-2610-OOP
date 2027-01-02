public class Main {
    public static void main(String[] args) {
        System.out.println("-- ASSIGNMENT #1 --");
        University university = new University(2);
        Course java = new Course("Programming", 1);
        Course math = new Course("Calculus");
        Course art = new Course("Art", 12);

        System.out.println("1. Empty catalogue");
        university.printAll();
        System.out.println("Average: " + university.averageEnrollment());

        System.out.println("\n2. Add and search");
        java.setTitle("Java");
        System.out.println("New title: " + java.getTitle());
        System.out.println("Default seats: " + math.getCapacity());
        System.out.println("Add Java: " + university.add(java));
        System.out.println("Add duplicate: " + university.add(java));
        System.out.println("Add Calculus: " + university.add(math));
        System.out.println("Add Art when full: " + university.add(art));
        System.out.println("Found: " + university.search(java.getId()));

        System.out.println("\n3. Registration and statistics");
        System.out.println("First enrollment: " + java.enroll());
        System.out.println("Second enrollment: " + java.enroll());
        System.out.println("Enrolled in Java: " + java.getEnrolled());
        System.out.println("Java has an open seat: " + java.canEnroll());
        university.printAll();
        System.out.println("Average: " + university.averageEnrollment());
        System.out.println("Available courses: " + university.countAvailable());
        System.out.println("Withdraw: " + java.withdraw());
        java.closeRegistration();
        System.out.println("Registration open: " + java.isRegistrationOpen());
        System.out.println("Enroll after closure: " + java.enroll());
        System.out.println(java.toString());

        System.out.println("\n4. Remove and reuse the slot");
        System.out.println("Remove Java: " + university.remove(java.getId()));
        System.out.println("Search removed ID: " + university.search(java.getId()));
        System.out.println("Remove again: " + university.remove(java.getId()));
        System.out.println("Add Art: " + university.add(art));
        university.printAll();

        System.out.println("\n5. Validation");
        try {
            new Course("History", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        System.out.println("Demo complete.");
    }
}