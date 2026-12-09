import javax.swing.JFrame;

public class Dino {
    private JFrame frame;
    private GamePanel gamePanel;

    public Dino() {
        frame = new JFrame("Dino Game - Coin & Lives Edition");
        gamePanel = new GamePanel();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(gamePanel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        gamePanel.startGame();
    }

    public static void main(String[] args) {
        new Dino();
    }
}