public class Predictor {
    
    public enum PredictorType {
        ORDER_1, ORDER_2, ADAPTIVE
    }

    public static int getPrediction(int[][] recon, int i, int j, PredictorType type) {
        int A = (j > 0) ? recon[i][j - 1] : 128;
        int C = (i > 0) ? recon[i - 1][j] : 128;
        int B = (i > 0 && j > 0) ? recon[i - 1][j - 1] : 128;

        int rawPrediction;

        switch (type) {
            case ORDER_1:
                rawPrediction = A;
                break;
            case ORDER_2:
                rawPrediction = A + C - B;
                break;
            case ADAPTIVE:
                if (B >= Math.max(A, C)) {
                    rawPrediction = Math.min(A, C);
                } else if (B <= Math.min(A, C)) {
                    rawPrediction = Math.max(A, C);
                } else {
                    rawPrediction = A + C - B;
                }
                break;
            default:
                rawPrediction = 128;
        }
        
        return Math.max(0, Math.min(rawPrediction, 255));
    }
}