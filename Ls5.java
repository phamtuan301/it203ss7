public class Ls5 {
    public static void main(String[] args) {
        int score = 8;
        if (score >= Config.MIN_SCORE &&  score <= Config.MAX_SCORE) {
            System.out.println("Diem hop le");
        } else {
            System.out.println("Diem khong hop le");
        }

        System.out.println("Max score: " + Config.MAX_SCORE);
        System.out.println("Min score: " + Config.MIN_SCORE);
    }
}
