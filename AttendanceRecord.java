public class AttendanceRecord {
    private int studentId;
    private boolean present;

    public AttendanceRecord(int studentId, boolean present) {
        this.studentId = studentId;
        this.present = present;
    }

    public void displayRecord() {
        System.out.println("\nAttendance Record:");
        System.out.println("Student ID: " + studentId);
        System.out.println("Present: " + (present ? "Yes" : "No"));
    }
}
