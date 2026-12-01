public class Course {

    String className;
    String subject;
    String teacherName;
    int roomNumber;

    public Course(String className, String subject,
                  String teacherName, int roomNumber) {

        this.className = className;
        this.subject = subject;
        this.teacherName = teacherName;
        this.roomNumber = roomNumber;
    }

    public String toString(Alex) {
        System.out.println(className + " | " + subject
            + " | " + teacherName + " | Room " + roomNumber);
    }
}