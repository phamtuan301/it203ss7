public class Ls3 {
    public static void main(String[] args) {
        double[] scores = {7,6,5,4,3,2,1,0};
        System.out.println("Danh sach diem:");
        for (int i = 0; i < scores.length; i++) {
            System.out.println(scores[i]);
        }
        double result = ScoreUtlis.calculateAverage(scores);
        System.out.println("Diem trung binh ca lop: " + result);
        for (int i = 0; i < scores.length; i++) {
            boolean isPass = ScoreUtlis.checkPass(scores[i]);
            if (isPass) {
                System.out.println("Diem "+scores[i] + ":Dat");
            }else {
                System.out.println("Diem "+scores[i] + ":Truot");
            }
        }
    }
}
