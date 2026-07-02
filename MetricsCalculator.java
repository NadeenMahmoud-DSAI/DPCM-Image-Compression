public class MetricsCalculator {

    public static void printMetrics(int[][] original, int[][] recon, Predictor.PredictorType type, int levels) {
        int height = original.length;
        int width = original[0].length;
        double mse = 0;
        
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                mse += Math.pow(original[i][j] - recon[i][j], 2);
            }
        }
        mse /= (width * height);

        int originalBits = width * height * 8;
        int originalBytes = originalBits / 8;
        
        int bitsPerPixel = (int) Math.ceil(Math.log(levels) / Math.log(2));
        int encodedBits = width * height * bitsPerPixel;
        int encodedBytes = encodedBits / 8;
        
        double compressionRatio = (double) originalBits / encodedBits;

        System.out.println("Predictor: " + type + " | Levels: " + levels);
        System.out.println("MSE: " + mse);
        System.out.println("Original Size: " + originalBytes + " Bytes (" + originalBits + " bits)");
        System.out.println("Compressed Size: " + encodedBytes + " Bytes (" + encodedBits + " bits)");
        System.out.println("Compression Ratio: " + compressionRatio);
        System.out.println("--------------------------------------------------");
    }
}