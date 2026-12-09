
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.Rectangle;

/**
 * Trieda reprezentuje dinosaura v hre Dino.
 * Zabezpecuje jeho pohyb, skakanie a vykreslovanie.
 */
public class Dinosaurus {
    private int x;
    private int y;
    private int width;
    private int height;

    private int speed;
    private int yVelocity;
    private boolean isJumping;

    private final int groundY;
    private final int gravity = 1;
    private final int jumpStrength = -16;

    private Polygon dinoShape;
    private Color dinoColor;
    private int shapeX;
    private int shapeY;

    /**
     * Vytvori noveho dinosaura na zadanej pozicii.
     *
     * @param startX pociatocna X-ova suradnica dinosaura
     * @param groundY suradnica zeme
     */
    public Dinosaurus(int startX, int groundY) {
        this.x = startX;
        this.groundY = groundY;
        this.width = 45;
        this.height = 50;
        this.y = groundY - this.height;
        this.speed = 6;
        this.yVelocity = 0;
        this.isJumping = false;

        this.dinoColor = new Color(35, 100, 55);
        this.createDinoPolygon();
        this.syncShapeToPosition();
    }

    private void createDinoPolygon() {
        this.dinoShape = new Polygon();
        this.dinoShape.addPoint(0, 15);
        this.dinoShape.addPoint(10, 0);
        this.dinoShape.addPoint(25, 0);
        this.dinoShape.addPoint(25, 10);
        this.dinoShape.addPoint(18, 10);
        this.dinoShape.addPoint(20, 25);
        this.dinoShape.addPoint(40, 25);
        this.dinoShape.addPoint(45, 50);
        this.dinoShape.addPoint(35, 50);
        this.dinoShape.addPoint(32, 35);
        this.dinoShape.addPoint(20, 35);
        this.dinoShape.addPoint(10, 50);
        this.dinoShape.addPoint(0, 35);
        this.shapeX = 0;
        this.shapeY = 0;
    }

    private void syncShapeToPosition() {
        int dx = this.x - this.shapeX;
        int dy = this.y - this.shapeY;
        this.dinoShape.translate(dx, dy);
        this.shapeX = this.x;
        this.shapeY = this.y;
    }

    /**
     * Spusti skok dinosaura, ak sa prave nenachadza vo vzduchu.
     */
    public void jump() {
        if (!this.isJumping) {
            this.yVelocity = this.jumpStrength;
            this.isJumping = true;
        }
    }

    /**
     * Aktualizuje polohu dinosaura pocas skoku
     * a zabezpecuje posobenie gravitacie.
     */
    public void update() {
        if (this.isJumping) {
            this.y += this.yVelocity;
            this.yVelocity += this.gravity;

            if (this.y >= this.groundY - this.height) {
                this.y = this.groundY - this.height;
                this.yVelocity = 0;
                this.isJumping = false;
            }
        }
        this.syncShapeToPosition();
    }

    /**
     * Vykresli dinosaura na hernej ploche.
     *
     * @param g graficky kontext pouzivany na vykreslovanie
     */
    public void draw(Graphics g) {
        Graphics2D g2d = (Graphics2D)g;

        g2d.setColor(this.dinoColor);
        g2d.fillPolygon(this.dinoShape);

        g2d.setColor(this.dinoColor.darker());
        g2d.drawPolygon(this.dinoShape);

        g2d.setColor(Color.WHITE);
        g2d.fillRect(this.x + 18, this.y + 3, 3, 3);
    }

    /**
     * Vrati obdlznik ohranicujuci dinosaura.
     *
     * @return obdlznik predstavujuci hranice dinosaura
     */
    public Rectangle getBounds() {
        return new Rectangle(this.x, this.y, this.width, this.height);
    }

    /**
     * Vrati aktualnu rychlost dinosaura.
     *
     * @return rychlost dinosaura
     */
    public int getSpeed() {
        return this.speed;
    }

    /**
     * Obnovi povodny stav dinosaura a nastavi ho na zem.
     */
    public void reset() {
        this.y = this.groundY - this.height;
        this.yVelocity = 0;
        this.isJumping = false;
        this.syncShapeToPosition();
    }
}
