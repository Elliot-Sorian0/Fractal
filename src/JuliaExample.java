import java.awt.image.BufferedImage;
import java.awt.Color;
import javax.swing.JFrame;

public class JuliaExample {
    private static final int WIDTH = 350;
    private static final int HEIGHT = 350;
    private static ComplexNumber c = new ComplexNumber(-0.223, 0.745);
    private double minX = -1.5;
    private double maxX = 1.5;
    private double minY = -1.5;
    private double maxY = 1.5;
    private BufferedImage image = null;
    private double threshold = 1;
    private int iterations = 50;

    public JuliaExample(){
        image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);

        for(int i = 0; i < WIDTH; i++){
            for(int j = 0; j < HEIGHT; j++){
                int t = escapeTime(new ComplexNumber(
                        (double)i*(maxX-minX)/(double)WIDTH + minX,
                        (double)j*(maxY-minY)/(double)HEIGHT + minY
                ));

                // 🎨 Gradiente azul/cian, interior negro
                if(t == iterations){
                    image.setRGB(i, j, Color.BLACK.getRGB());
                } else {
                    float ratio = (float) t / iterations;
                    Color color = new Color(0, (int)(200 * ratio), (int)(255 * ratio));
                    image.setRGB(i, j, color.getRGB());
                }
            }
        }

        JFrame f = new JFrame("Julia Example"){
            @Override
            public void paint(java.awt.Graphics g){
                g.drawImage(image, 0, 0, null);
            }
        };
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(WIDTH, HEIGHT);
        f.repaint();
        f.setVisible(true);
    }

    // 🔢 Devuelve cuántas iteraciones tardó en escapar
    private int escapeTime(ComplexNumber cn){
        for(int i = 0; i < iterations; i++){
            cn = cn.square().add(c);
            if(cn.magnitude() > threshold * threshold) return i;
        }
        return iterations;
    }

    public static void main(String[] args){
        new JuliaExample();
    }
}

class ComplexNumber {
    private double a, b;

    public ComplexNumber(double a, double b){
        this.a = a;
        this.b = b;
    }

    public ComplexNumber square(){
        return new ComplexNumber(this.a*this.a - this.b*this.b, 2*this.a*this.b);
    }

    public ComplexNumber add(ComplexNumber cn){
        return new ComplexNumber(this.a+cn.a, this.b+cn.b);
    }

    public double magnitude(){
        return a*a + b*b;
    }
}