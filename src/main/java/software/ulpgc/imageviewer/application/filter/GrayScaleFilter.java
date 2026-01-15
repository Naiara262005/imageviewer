package software.ulpgc.imageviewer.application.filter;

import software.ulpgc.imageviewer.architecture.filter.Filter;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class GrayScaleFilter implements Filter {
    @Override
    public byte[] apply(byte[] bitmap) {
        try { return process(bitmap); } catch (IOException e) { return bitmap; }
    }

    private byte[] process(byte[] bytes) throws IOException {
        BufferedImage original = ImageIO.read(new ByteArrayInputStream(bytes));
        BufferedImage gray = toGray(original);
        return toBytes(gray);
    }

    private BufferedImage toGray(BufferedImage img) {
        BufferedImage gray = new BufferedImage(img.getWidth(), img.getHeight(), BufferedImage.TYPE_BYTE_GRAY);
        gray.getGraphics().drawImage(img, 0, 0, null);
        return gray;
    }

    private byte[] toBytes(BufferedImage img) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(img, "jpg", out);
        return out.toByteArray();
    }
}