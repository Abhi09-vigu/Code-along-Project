public class Main {
    public static void main(String[] args) {
        Student student = new Student("Alice", "10th Grade");
        Teacher teacher = new Teacher("Mr. John", "Mathematics");
        Staff staff = new Staff("Mary", "Librarian");

        System.out.println("--- Student Details ---");
        student.displayDetails();

        System.out.println("\n--- Teacher Details ---");
        teacher.displayDetails();

        System.out.println("\n--- Staff Details ---");
        staff.displayDetails();

        
        AttendanceRecord record = new AttendanceRecord(student.getId(), true);
        record.displayRecord();
    }
}
