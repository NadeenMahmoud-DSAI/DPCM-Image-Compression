public class DPCMEngine {

    public static int[][] process(int[][] original, Predictor.PredictorType type, int levels) {
        int height = original.length;
        int width = original[0].length;
        int[][] reconstructed = new int[height][width];
        
        double stepSize = 510.0 / levels;

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                int pred = Predictor.getPrediction(reconstructed, i, j, type);
                int actual = original[i][j];
                
                int error = actual - pred;

                int qIndex = (int) Math.floor((error + 255) / stepSize);
                qIndex = Math.max(0, Math.min(qIndex, levels - 1));

                int deqError = (int) ((qIndex * stepSize) - 255 + (stepSize / 2));
                
                int reconPixel = pred + deqError;
                reconstructed[i][j] = Math.max(0, Math.min(reconPixel, 255));
            }
        }
        return reconstructed;
    }
}