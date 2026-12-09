import javax.swing.JFrame;

/**
 * Hlavna trieda hry Dino.
 * Vytvara hlavne okno, pridava hernu plochu a spusta hru.
 */
public class Dino {
    private JFrame frame;
    private GamePanel gamePanel;

    /**
     * Vytvori a nastavi hlavne okno hry.
     * Prida hernu plochu a spusti hru.
     */
    public Dino() {
        this.frame = new JFrame("Dino Game - Coin & Lives Edition");
        this.gamePanel = new GamePanel();

        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.frame.setResizable(false);
        this.frame.add(this.gamePanel);
        this.frame.pack();
        this.frame.setLocationRelativeTo(null);
        this.frame.setVisible(true);

        this.gamePanel.startGame();
    }

    /**
     * Hlavna vstupna metoda programu, ktora spusti hru Dino.
     *
     * @param args argumenty prikazoveho riadka
     */
    public static void main(String[] args) {
        new Dino();
    }
}