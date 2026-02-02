public class Ls4 {
    public static void main(String[] args) {
        ClassRoom sv1 = new ClassRoom("A");
        ClassRoom sv2 = new ClassRoom("B");
        ClassRoom sv3 = new ClassRoom("C");

        sv1.contribute(100);
        sv2.contribute(200);
        sv3.contribute(300);

        ClassRoom.show();
    }
}
