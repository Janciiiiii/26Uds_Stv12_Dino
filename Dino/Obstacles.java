import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Obstacles {
    // Atribúty podľa diagramu
    private int x;
    private int y;
    private int width;
    private int height;
    private int speed;

    // Konštruktor na inicializáciu prekážky
    public Obstacles(int x, int y, int width, int height, int speed) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed = speed;
    }

    // Posun prekážky smerom doľava
    public void move() {
        x -= speed;
    }

    // Vykreslenie prekážky na obrazovku
    public void draw(Graphics g) {
        g.setColor(Color.GREEN); // Môžeš zmeniť farbu alebo nahradiť obrázkom (BufferedImage)
        g.fillRect(x, y, width, height);
    }

    // Vráti ohraničenie prekážky pre detekciu kolízií
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    // Voliteľné gettery a settery (ak ich budeš potrebovať v GamePanel, napr. na kontrolu, či prekážka odišla z obrazovky)
    public int getX() {
        return x;
    }

    public int getWidth() {
        return width;
    }
}