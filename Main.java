public class Main {

    public static void main(String[] args) {
        try {
            String inputPath = (args.length > 0) ? args[0] : "input.jpg";
            int[][] originalImage = ImageIOHandler.loadGrayscale(inputPath);

            Predictor.PredictorType[] types = {
                Predictor.PredictorType.ORDER_1, 
                Predictor.PredictorType.ORDER_2, 
                Predictor.PredictorType.ADAPTIVE
            };
            int[] levels = {8, 16, 32};

            for (Predictor.PredictorType type : types) {
                for (int level : levels) {
                    int[][] reconstructed = DPCMEngine.process(originalImage, type, level);
                    MetricsCalculator.printMetrics(originalImage, reconstructed, type, level);
                    ImageIOHandler.saveImage(reconstructed, type, level);
                }
            }
        } catch (Exception e) {
            System.err.println("Execution failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}