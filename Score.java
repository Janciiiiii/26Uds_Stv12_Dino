import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

/**
 * Trieda zabezpecuje spravu a zobrazovanie skore v hre Dino.
 * Uchovava aktualne a najvyssie dosiahnute skore.
 */
public class Score {
    private int currentScore;
    private int highScore;

    /**
     * Vytvori novy objekt skore a nastavi hodnoty na nulu.
     */
    public Score() {
        this.currentScore = 0;
        this.highScore = 0;
    }

    /**
     * Zvysi aktualne skore o jeden bod.
     * Ak je nove skore vyssie ako doterajsie maximum,
     * aktualizuje aj najvyssie dosiahnute skore.
     */
    public void addPoint() {
        this.currentScore += 1;
        if (this.currentScore > this.highScore) {
            this.highScore = this.currentScore;
        }
    }

    /**
     * Zvysi aktualne skore o zadany pocet bonusovych bodov.
     * V pripade potreby aktualizuje najvyssie dosiahnute skore.
     *
     * @param bonus pocet bonusovych bodov
     */
    public void addBonusPoints(int bonus) {
        this.currentScore += bonus;
        if (this.currentScore > this.highScore) {
            this.highScore = this.currentScore;
        }
    }

    /**
     * Vynuluje aktualne skore.
     * Najvyssie dosiahnute skore zostava zachovane.
     */
    public void reset() {
        this.currentScore = 0;
    }

    /**
     * Vykresli aktualne a najvyssie dosiahnute skore na hernej ploche.
     *
     * @param g graficky kontext pouzivany na vykreslovanie
     */
    public void draw(Graphics g) {
        g.setColor(Color.DARK_GRAY);
        g.setFont(new Font("SansSerif", Font.BOLD, 18));
        g.drawString("Skóre: " + this.currentScore, 560, 35);
        g.drawString("Najvyššie: " + this.highScore, 560, 60);
    }

    /**
     * Vrati aktualne dosiahnute skore.
     *
     * @return aktualne skore
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
    
    /**
     * Vrati najvyssie dosiahnute skore.
     *
     * @return najvyssie dosiahnute skore
     */
    public int getHighScore() {
        return this.highScore;
    }
}