import java.util.Random;
import javax.swing.*;

public class Corredor extends Thread {
    private String nombre;
    private JLabel sprite;
    private int metaX;
    private Interfaz ventana;
    private Random random;
    private boolean llegoMeta = false;

    public Corredor(String nombre, JLabel sprite, int metaX, Interfaz ventana) {
        this.nombre = nombre;
        this.sprite = sprite;
        this.metaX = metaX;
        this.ventana = ventana;
        this.random = new Random();
    }

    @Override
    public void run() {
        while (!llegoMeta) {
            int paso = 1 + random.nextInt(8);
            int dormirMs = 35 + random.nextInt(45);

            SwingUtilities.invokeLater(() -> {
                if (llegoMeta) {
                    return;
                }
                int nuevaX = sprite.getX() + paso;
                sprite.setLocation(nuevaX, sprite.getY());

                if (nuevaX + sprite.getWidth() >= metaX) {
                    llegoMeta = true;
                    ventana.registrarLlegada(nombre);
                }
            });

            try {
                Thread.sleep(dormirMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}