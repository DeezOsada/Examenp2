import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import javax.swing.JPanel;

public class PetIllustration extends JPanel {
    private static final Color FONDO = new Color(249, 218, 183);
    private static final Color PERRO = new Color(190, 132, 83);
    private static final Color GATO = new Color(133, 151, 139);
    private static final Color OSCURO = new Color(75, 58, 52);
    private static final Color ROSA = new Color(224, 146, 151);
    private static final Color CREMA = new Color(255, 241, 220);

    public PetIllustration() {
        setOpaque(false);
        setPreferredSize(new Dimension(190, 120));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        drawPet(g, 14, 22, PERRO, false);
        drawPet(g, 92, 22, GATO, true);
        g.dispose();
    }

    private void drawPet(Graphics2D g, int x, int y, Color pelaje, boolean gato) {
        g.setColor(FONDO);
        g.fill(new Ellipse2D.Double(x - 3, y - 10, 78, 82));

        g.setColor(pelaje.darker());
        if (gato) {
            Path2D orejaIzquierda = new Path2D.Double();
            orejaIzquierda.moveTo(x + 9, y + 22);
            orejaIzquierda.lineTo(x + 8, y - 2);
            orejaIzquierda.lineTo(x + 29, y + 13);
            orejaIzquierda.closePath();
            Path2D orejaDerecha = new Path2D.Double();
            orejaDerecha.moveTo(x + 43, y + 13);
            orejaDerecha.lineTo(x + 64, y - 2);
            orejaDerecha.lineTo(x + 62, y + 24);
            orejaDerecha.closePath();
            g.fill(orejaIzquierda);
            g.fill(orejaDerecha);
            g.setColor(ROSA);
            g.fillOval(x + 14, y + 7, 9, 12);
            g.fillOval(x + 49, y + 7, 9, 12);
        } else {
            g.fillRoundRect(x + 3, y + 4, 20, 39, 17, 17);
            g.fillRoundRect(x + 46, y + 4, 20, 39, 17, 17);
            g.setColor(ROSA);
            g.fillRoundRect(x + 9, y + 10, 8, 24, 8, 8);
            g.fillRoundRect(x + 52, y + 10, 8, 24, 8, 8);
        }

        g.setColor(pelaje);
        g.fill(new Ellipse2D.Double(x + 5, y + 7, 60, 58));
        g.setColor(CREMA);
        g.fill(new Ellipse2D.Double(x + 17, y + 35, 36, 24));

        g.setColor(OSCURO);
        g.fill(new Ellipse2D.Double(x + 19, y + 29, 5, 6));
        g.fill(new Ellipse2D.Double(x + 46, y + 29, 5, 6));
        g.setColor(Color.WHITE);
        g.fillOval(x + 20, y + 29, 2, 2);
        g.fillOval(x + 47, y + 29, 2, 2);

        g.setColor(ROSA);
        g.fill(new Ellipse2D.Double(x + 17, y + 40, 8, 5));
        g.fill(new Ellipse2D.Double(x + 45, y + 40, 8, 5));
        g.setColor(OSCURO);
        g.fill(new Ellipse2D.Double(x + 31, y + 40, 7, 5));
        g.setStroke(new BasicStroke(1.7f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawArc(x + 28, y + 43, 8, 7, 0, 85);
        g.drawArc(x + 34, y + 43, 8, 7, 95, 85);
    }
}
