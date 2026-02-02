public class ClassRoom {
    static double classFund = 0;
    String studentName;
    public ClassRoom(String studentName) {
        this.studentName = studentName;
    }
    public void contribute (double amount) {
        classFund += amount;
        System.out.println("Contribute student " + studentName + ": " + amount);
    }
    public static void show() {
        System.out.println("Quy lop:" + classFund);
    }
}
