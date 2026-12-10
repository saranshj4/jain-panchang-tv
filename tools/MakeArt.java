import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/** Draws the TV banner (320x180) and app icon (96x96). Run: java tools/MakeArt.java */
public class MakeArt {
    static final Color BG1 = new Color(0x3A1C0C), BG2 = new Color(0x7A3A10), MOON = new Color(0xF7EBD3), INK = new Color(0xFFE3B8);

    public static void main(String[] a) throws Exception {
        ImageIO.write(banner(), "png", new File("res/drawable-nodpi/banner.png"));
        ImageIO.write(icon(96), "png", new File("res/mipmap-xhdpi/ic_launcher.png"));
    }

    static Graphics2D g(BufferedImage b) {
        Graphics2D g = b.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        return g;
    }

    /** A waxing gibbous moon with a soft glow. */
    static void moon(Graphics2D g, float cx, float cy, float r) {
        g.setPaint(new RadialGradientPaint(cx, cy, r * 2.6f, new float[] {0f, 1f},
                new Color[] {new Color(255, 217, 160, 90), new Color(255, 217, 160, 0)}));
        g.fill(new Ellipse2D.Float(cx - r * 2.6f, cy - r * 2.6f, r * 5.2f, r * 5.2f));
        g.setColor(new Color(255, 255, 255, 50));
        g.fill(new Ellipse2D.Float(cx - r, cy - r, 2 * r, 2 * r));
        Area lit = new Area(new Ellipse2D.Float(cx - r, cy - r, 2 * r, 2 * r));
        lit.intersect(new Area(new Rectangle2D.Float(cx, cy - r, r, 2 * r))); // right half
        float k = 0.55f; // gibbous: terminator bulges left
        lit.add(new Area(new Ellipse2D.Float(cx - r * k, cy - r, 2 * r * k, 2 * r)));
        g.setColor(MOON);
        g.fill(lit);
    }

    static void background(Graphics2D g, int w, int h) {
        g.setPaint(new GradientPaint(0, 0, BG1, w, h, BG2));
        g.fillRect(0, 0, w, h);
    }

    static BufferedImage banner() {
        int w = 320, h = 180;
        BufferedImage b = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = g(b);
        background(g, w, h);
        moon(g, 252, 86, 40);
        g.setColor(INK);
        g.setFont(new Font("Kohinoor Devanagari", Font.BOLD, 40));
        g.drawString("जैन पंचांग", 22, 92);
        g.setColor(new Color(255, 227, 184, 200));
        g.setFont(new Font("Avenir Next", Font.PLAIN, 21));
        g.drawString("Jain Panchang", 24, 128);
        g.dispose();
        return b;
    }

    static BufferedImage icon(int s) {
        BufferedImage b = new BufferedImage(s, s, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = g(b);
        g.setClip(new RoundRectangle2D.Float(0, 0, s, s, s * 0.4f, s * 0.4f));
        background(g, s, s);
        moon(g, s / 2f, s / 2f, s * 0.3f);
        g.dispose();
        return b;
    }
}
