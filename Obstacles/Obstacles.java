
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

/**
 * Trieda reprezentuje prekazky a mince v hre Dino.
 * Zabezpecuje ich pohyb, vykreslovanie a evidenciu zbierania minci.
 */
public class Obstacles {
    private int x;
    private int y;
    private int width;
    private int height;
    private int speed;
    private boolean isCoin;
    private boolean collected;

    /**
     * Vytvori novu prekazku alebo mincu na zadanej pozicii.
     *
     * @param x pociatocna X-ova suradnica objektu
     * @param groundY suradnica zeme
     * @param speed rychlost pohybu objektu
     * @param isCoin urcuje, ci ide o mincu
     */
    public Obstacles(int x, int groundY, int speed, boolean isCoin) {
        this.x = x;
        this.speed = speed;
        this.isCoin = isCoin;
        this.collected = false;

        if (isCoin) {
            this.width = 22;
            this.height = 22;
            this.y = groundY - 85;
        } else {
            this.width = 26;
            this.height = 46;
            this.y = groundY - this.height;
        }
    }

    /**
     * Posunie objekt dolava podla jeho aktualnej rychlosti.
     */
    public void move() {
        this.x -= this.speed;
    }

    /**
     * Vykresli prekazku alebo mincu na hernej ploche.
     * Zbieranu mincu nevykresli.
     *
     * @param g graficky kontext pouzivany na vykreslovanie
     */
    public void draw(Graphics g) {
        if (this.collected) {
            return;
        }

        if (this.isCoin) {
            g.setColor(new Color(245, 195, 25));
            g.fillOval(this.x, this.y, this.width, this.height);
            g.setColor(new Color(200, 145, 10));
            g.drawOval(this.x, this.y, this.width, this.height);
        } else {
            g.setColor(new Color(185, 45, 45));
            g.fillRect(this.x, this.y, this.width, this.height);
        }
    }

    /**
     * Vrati obdlznik ohranicujuci objekt.
     *
     * @return obdlznik predstavujuci hranice objektu
     */
    public Rectangle getBounds() {
        return new Rectangle(this.x, this.y, this.width, this.height);
    }

    /**
     * Vrati aktualnu X-ovu suradnicu objektu.
     *
     * @return X-ova suradnica objektu
     */
    public int getX() {
        return this.x;
    }

    /**
     * Vrati sirku objektu.
     *
     * @return sirka objektu
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Zisti, ci objekt predstavuje mincu.
     *
     * @return true, ak ide o mincu, inak false
     */
    public boolean isCoin() {
        return this.isCoin;
    }

    /**
     * Zisti, ci bola minca uz zbierana.
     *
     * @return true, ak bola minca zbierana, inak false
     */
    public boolean isCollected() {
        return this.collected;
    }

    /**
     * Nastavi stav zbierania mince.
     *
     * @param collected urcuje, ci bola minca zbierana
     */
    public void setCollected(boolean collected) {
        this.collected = collected;
    }
}
