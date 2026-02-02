class Student {
    String studentId;
    String studentName;
    static int totalStudent = 0;
    public Student(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        totalStudent++;
    }
    public void display() {
        System.out.println(studentId + " " + studentName);
    }
    public static void showTotal() {
        System.out.println(totalStudent);
    }
}
public class Ls1 {
    public static void main(String[] args) {
        Student s1 = new Student("SV01", "A");
        Student s2 = new Student("SV02", "B");
        Student s3 = new Student("SV03", "C");

        s1.display();
        s2.display();
        s3.display();
        Student.showTotal();
    }
}
