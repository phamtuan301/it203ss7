public class ScoreUtlis {
    public static boolean checkPass (double score) {
        return score >= 5;
    }
    public static double calculateAverage (double[] score) {
        double sum = 0;
        for (int i = 0; i < score.length; i++) {
            sum += score[i];
        }
        return sum / score.length;
    }
}
