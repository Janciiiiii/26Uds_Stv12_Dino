
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * Trieda predstavuje hlavnu hernu plochu hry Dino.
 * Zabezpecuje vykreslovanie hry, aktualizaciu herneho stavu,
 * pohyb objektov, kontrolu kolizii a ovladanie pomocou klavesnice.
 */
public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private Dinosaurus dinosaurus;
    private ArrayList<Obstacles> obstacles;
    private Score score;
    private Timer timer;
    private boolean isGameOver;

    private final int panelWidth = 800;
    private final int panelHeight = 320;
    private final int groundY = 250;
    private final int startingLives = 3;
    private final int coinBonus = 25;

    private int obstacleSpeed = 6;
    private int lastSpeedIncrease = 0;
    private final int maxObstacleSpeed = 12;

    private int lives;
    private int invulnerabilityTicks;
    private int spawnCooldown;
    private int frameCounter;
    private Random random;

    /**
     * Vytvori hernu plochu a inicializuje herne objekty,
     * pocet zivotov, skore a casovac hry.
     */
    public GamePanel() {
        this.setPreferredSize(new Dimension(this.panelWidth, this.panelHeight));
        this.setBackground(new Color(245, 247, 250));
        this.setFocusable(true);
        this.addKeyListener(this);

        this.random = new Random();
        this.dinosaurus = new Dinosaurus(80, this.groundY);
        this.obstacles = new ArrayList<>();
        this.score = new Score();
        this.lives = this.startingLives;
        this.invulnerabilityTicks = 0;
        this.spawnCooldown = 40;
        this.frameCounter = 0;
        this.isGameOver = false;

        this.timer = new Timer(16, this);
    }

    /**
     * Spusti herny casovac a poziada o ziskanie fokusu hernej plochy.
     */
    public void startGame() {
        this.timer.start();
        this.requestFocusInWindow();
    }

    /**
     * Obnovi povodny stav hry a spusti novu hru.
     * Nastavi povodny pocet zivotov, skore a rychlost prekazok.
     */
    private void restartGame() {
        this.dinosaurus.reset();
        this.obstacles.clear();
        this.score.reset();

        this.lives = this.startingLives;
        this.invulnerabilityTicks = 0;
        this.spawnCooldown = 40;
        this.frameCounter = 0;
        this.obstacleSpeed = 6;
        this.lastSpeedIncrease = 0;
        this.isGameOver = false;

        this.timer.start();
        this.requestFocusInWindow();
    }

    /**
     * Aktualizuje herny stav, pohyb dinosaura a prekazok,
     * vytvaranie novych objektov a kontrolu kolizii.
     */
    public void updateGame() {
        if (this.isGameOver) {
            return;
        }

        this.frameCounter++;
        if (this.frameCounter % 8 == 0) {
            this.score.addPoint();
        }

        // Postupne zvysovanie rychlosti kazdych 100 bodov.
        if (this.score.getCurrentScore() >= this.lastSpeedIncrease + 100
                && this.obstacleSpeed < this.maxObstacleSpeed) {
            this.obstacleSpeed++;
            this.lastSpeedIncrease += 100;
        }

        if (this.invulnerabilityTicks > 0) {
            this.invulnerabilityTicks--;
        }

        this.dinosaurus.update();

        this.spawnCooldown--;
        if (this.spawnCooldown <= 0) {
            boolean spawnCoin = this.random.nextInt(100) < 35;
            this.obstacles.add(new Obstacles(
                this.panelWidth + 20,
                this.groundY,
                this.obstacleSpeed,
                spawnCoin
            ));
            this.spawnCooldown = 55 + this.random.nextInt(55);
        }

        Iterator<Obstacles> iterator = this.obstacles.iterator();
        while (iterator.hasNext()) {
            Obstacles obs = iterator.next();
            obs.move();
            if (obs.getX() + obs.getWidth() < -20) {
                iterator.remove();
            }
        }

        this.checkCollisions();
    }

    /**
     * Kontroluje kolizie dinosaura s prekazkami a mincami.
     * Pri zbierani mince prida bonusove body a pri naraze
     * na prekazku znizi pocet zivotov.
     */
    public void checkCollisions() {
        for (Obstacles obs : this.obstacles) {
            if (obs.isCollected()) {
                continue;
            }

            if (this.dinosaurus.getBounds().intersects(obs.getBounds())) {
                if (obs.isCoin()) {
                    obs.setCollected(true);
                    this.score.addBonusPoints(this.coinBonus);
                } else if (this.invulnerabilityTicks == 0) {
                    this.lives--;
                    this.invulnerabilityTicks = 50;
                    if (this.lives <= 0) {
                        this.lives = 0;
                        this.isGameOver = true;
                        this.timer.stop();
                    }
                }
            }
        }
    }

    /**
     * Vykresli hernu plochu, dinosaura, prekazky, mince,
     * skore, pocet zivotov a obrazovku konca hry.
     *
     * @param g graficky kontext pouzivany na vykreslovanie
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(new Color(90, 95, 105));
        g.drawLine(0, this.groundY, this.panelWidth, this.groundY);

        if (this.invulnerabilityTicks == 0 || this.invulnerabilityTicks % 6 < 3) {
            this.dinosaurus.draw(g);
        }

        for (Obstacles obs : this.obstacles) {
            obs.draw(g);
        }

        this.score.draw(g);

        g.setColor(new Color(200, 35, 55));
        g.setFont(new Font("SansSerif", Font.BOLD, 18));
        g.drawString("Životy: " + this.lives + " / " + this.startingLives, 25, 35);

        g.setColor(Color.GRAY);
        g.setFont(new Font("SansSerif", Font.PLAIN, 13));
        g.drawString("Minca = +" + this.coinBonus
                + " bodov | Skok: MEDZERNÍK / ŠÍPKA HORE", 25, 300);

        if (this.isGameOver) {
            g.setColor(new Color(0, 0, 0, 140));
            g.fillRect(0, 0, this.panelWidth, this.panelHeight);

            g.setColor(Color.WHITE);
            g.setFont(new Font("SansSerif", Font.BOLD, 32));
            g.drawString("KONIEC HRY", 300, 135);

            g.setFont(new Font("SansSerif", Font.PLAIN, 18));
            g.drawString("Stlač R pre novú hru", 305, 175);
        }
    }

    /**
     * Reaguje na udalost casovaca a zabezpecuje aktualizaciu
     * a prekreslenie hernej plochy.
     *
     * @param e udalost vyvolana casovacom
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        this.updateGame();
        this.repaint();
    }

    /**
     * Spracuje stlacenie klavesu.
     * Umoznuje dinosaurovi skakat alebo restartovat hru.
     *
     * @param e udalost stlacenia klavesu
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (!this.isGameOver
                && (code == KeyEvent.VK_SPACE || code == KeyEvent.VK_UP)) {
            this.dinosaurus.jump();
        } else if (this.isGameOver && code == KeyEvent.VK_R) {
            this.restartGame();
        }
    }

    /**
     * Spracuje uvolnenie klavesu.
     *
     * @param e udalost uvolnenia klavesu
     */
    @Override
    public void keyReleased(KeyEvent e) {
    }

    /**
     * Spracuje napisanie znaku na klavesnici.
     *
     * @param e udalost napisania znaku
     */
    @Override
    public void keyTyped(KeyEvent e) {
    }
}
