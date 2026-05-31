import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JFrame;

public class FractalTree extends JFrame {

    public FractalTree() {
        super("Fractal Tree");
        setBounds(100, 100, 800, 600);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void drawTree(Graphics g, int x1, int y1, double angle, int depth) {
        if (depth == 0) return;
        int x2 = x1 + (int) (Math.cos(Math.toRadians(angle)) * depth * 10.0);
        int y2 = y1 + (int) (Math.sin(Math.toRadians(angle)) * depth * 10.0);

        // 🎨 Color según profundidad: tronco café, ramas verdes
        if (depth > 4) {
            g.setColor(new Color(101, 67, 33)); // café oscuro (tronco)
        } else {
            g.setColor(new Color(34, 139, 34));  // verde (ramas)
        }

        g.drawLine(x1, y1, x2, y2);

        // 📐 Ángulo cambiado de 20 a 30 (ramas más abiertas)
        drawTree(g, x2, y2, angle - 30, depth - 1);
        drawTree(g, x2, y2, angle + 30, depth - 1);
    }

    @Override
    public void paint(Graphics g) {
        // 🌑 Fondo negro
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        // 🌳 Profundidad cambiada de 9 a 11 (más ramas)
        drawTree(g, 400, 500, -90, 11);
    }

    public static void main(String[] args) {
        new FractalTree().setVisible(true);
    }
}