import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class BitmapGenerator {
    public static void main(String[] args) {
        try {
            int width = 600;
            int height = 400;

            // 비트맵 객체 생성
            BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_3BYTE_BGR);
            Graphics2D g = image.createGraphics();

            // 배경 흰색
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, width, height);

            // 텍스트 스타일
            g.setColor(Color.BLACK);
            g.setFont(new Font("Malgun Gothic", Font.PLAIN, 32));
            g.drawString("-25 + 85℃", 180, 80);

            // BMP 파일 저장
            File outputFile = new File("myBitmap.bmp");
            ImageIO.write(image, "bmp", outputFile);

            System.out.println("Bitmap 이미지 생성 완료: " + outputFile.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}