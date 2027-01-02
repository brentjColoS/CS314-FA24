import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import javax.imageio.ImageIO;

/** Draw the six-city fixture without a map service or external fonts. */
final class RouteDiagram {
    private static final Color INK = new Color(0x102334);
    private static final Color PAPER = new Color(0xF3F8FD);
    private static final Color MUTED = new Color(0xAEBDCC);
    private static final Color TEAL = new Color(0x57E8C6);
    private static final Color GOLD = new Color(0xFFC775);

    static void render(List<TourDemo.Loop> loops) throws IOException {
        var image = new BufferedImage(2400, 1200, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        g.scale(2, 2);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(INK);
        g.fillRect(0, 0, 1200, 600);
        g.setColor(new Color(0x143242));
        g.fillRect(400, 76, 400, 524);
        g.setColor(new Color(0x345063));
        g.drawLine(0, 76, 1200, 76);
        g.drawLine(400, 76, 400, 600);
        g.drawLine(800, 76, 800, 600);
        g.setColor(PAPER);
        g.setFont(new Font("SansSerif", Font.BOLD, 24));
        g.drawString("Colorado round trip", 30, 47);
        g.setColor(MUTED);
        g.setFont(new Font("SansSerif", Font.PLAIN, 21));
        String caption = "Six stops   /   Great-circle miles   /   Return to Denver";
        g.drawString(caption, 1170 - g.getFontMetrics().stringWidth(caption), 46);

        Color[] colors = {MUTED, TEAL, GOLD};
        for (int i = 0; i < loops.size(); i++) {
            drawLoop(g, loops.get(i), colors[i]);
            g.translate(400, 0);
        }
        g.dispose();
        Path path = Path.of("target", "colorado.png");
        Files.createDirectories(path.getParent());
        ImageIO.write(image, "png", path.toFile());
        System.out.println("Diagram: " + path);
    }

    private static void drawLoop(Graphics2D g, TourDemo.Loop loop, Color color) {
        g.setColor(PAPER);
        g.setFont(new Font("SansSerif", Font.BOLD, 25));
        center(g, loop.label(), 200, 118);
        g.setColor(color);
        g.setFont(new Font("SansSerif", Font.BOLD, 45));
        center(g, String.format(Locale.US, "%,d mi", loop.miles()), 200, 170);

        // Local equirectangular projection; latitude increases toward the top.
        Point[] points = loop.stops().stream().map(p -> new Point(
            (int) Math.round(192 + (Math.toDegrees(p.lonRadians()) + 106.22) * 72.5),
            (int) Math.round(236 + (40.59 - Math.toDegrees(p.latRadians())) * 92.5)
        )).toArray(Point[]::new);
        g.setStroke(new BasicStroke(4));
        for (int i = 0; i < points.length; i++) {
            Point a = points[i], b = points[(i + 1) % points.length];
            g.drawLine(a.x, a.y, b.x, b.y);
        }
        for (int i = 0; i < points.length; i++) {
            int x = points[i].x, y = points[i].y;
            g.setColor(i == 0 ? PAPER : color);
            g.fillOval(x - 16, y - 16, 32, 32);
            if (i == 0) {
                g.setStroke(new BasicStroke(2));
                g.drawOval(x - 21, y - 21, 42, 42);
            }
            g.setColor(INK);
            g.setFont(new Font("SansSerif", Font.BOLD, 18));
            center(g, Integer.toString(i + 1), x, y + 6);

            g.setColor(PAPER);
            g.setFont(new Font("SansSerif", Font.PLAIN, 19));
            String city = loop.stops().get(i).get("name");
            switch (city) {
                case "Denver" -> g.drawString(city, x + 28, y + 7);
                case "Aspen" -> g.drawString(city, x - 45 - g.getFontMetrics().stringWidth(city), y + 7);
                case "Steamboat Springs" -> center(g, "Steamboat", x - 24, y - 29);
                case "Fort Collins" -> center(g, city, x, y - 24);
                default -> center(g, city, x, y + 40);
            }
        }
    }

    private static void center(Graphics2D g, String label, int x, int y) {
        g.drawString(label, x - g.getFontMetrics().stringWidth(label) / 2, y);
    }
}
