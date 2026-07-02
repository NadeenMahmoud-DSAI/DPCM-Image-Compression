import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class ImageIOHandler {

    public static int[][] loadGrayscale(String path) throws Exception {
        File inputFile = new File(path);
        if (!inputFile.exists()) {
            throw new java.io.FileNotFoundException("Input file not found: " + path);
        }
        
        BufferedImage img = ImageIO.read(inputFile);
        int width = img.getWidth();
        int height = img.getHeight();
        int[][] original = new int[height][width];
        
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                int rgb = img.getRGB(j, i);
                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = rgb & 0xFF;
                original[i][j] = (r + g + b) / 3;
            }
        }
        return original;
    }

    public static void saveImage(int[][] recon, Predictor.PredictorType type, int levels) throws Exception {
        int height = recon.length;
        int width = recon[0].length;
        BufferedImage outImg = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                int pixel = recon[i][j];
                int rgb = (255 << 24) | (pixel << 16) | (pixel << 8) | pixel;
                outImg.setRGB(j, i, rgb);
            }
        }
        File outFile = new File("recon_" + type + "_" + levels + ".png");
        ImageIO.write(outImg, "png", outFile);
    }
}