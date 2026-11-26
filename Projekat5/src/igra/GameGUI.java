package igra;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class GameGUI extends JFrame {
    private JTextField tfIme = new JTextField(12);
    private JTextField tfHealth = new JTextField(12);
    private JTextField tfX = new JTextField(12);
    private JTextField tfY = new JTextField(12);
    private JComboBox<String> cbKolajder =
            new JComboBox<>(new String[]{"Pravougaonik 40x24", "Kvadrat 32x32"});
    private JButton btnPokreni = new JButton("Pokreni igru");
    private JButton btnSacuvaj = new JButton("Sačuvaj");
    private JTextArea taRezultat = new JTextArea(20, 45);

    private Game game;

    public GameGUI() {
        super("Game Setup");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel forma = new JPanel(new GridLayout(5, 2, 5, 8));
        forma.setBorder(BorderFactory.createTitledBorder("Igrač"));
        forma.add(new JLabel("Ime:"));            forma.add(tfIme);
        forma.add(new JLabel("Health (0-100):")); forma.add(tfHealth);
        forma.add(new JLabel("X pozicija:"));     forma.add(tfX);
        forma.add(new JLabel("Y pozicija:"));     forma.add(tfY);
        forma.add(new JLabel("Kolajder:"));       forma.add(cbKolajder);

        JPanel dugmad = new JPanel(new GridLayout(2, 1, 5, 8));
        dugmad.add(btnPokreni);
        dugmad.add(btnSacuvaj);

        JPanel lijevo = new JPanel(new BorderLayout());
        lijevo.add(forma, BorderLayout.NORTH);
        lijevo.add(dugmad, BorderLayout.SOUTH);

        taRezultat.setEditable(false);
        taRezultat.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(taRezultat);
        scroll.setBorder(BorderFactory.createTitledBorder("Rezultat"));

        add(lijevo, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        btnPokreni.addActionListener(e -> pokreniIgru());
        btnSacuvaj.addActionListener(e -> sacuvaj());

        pack();
        setLocationRelativeTo(null);
    }

    private Collidable napraviKolajder() {
        if (cbKolajder.getSelectedIndex() == 0) {
            return new RectangleCollider(40, 24);
        }
        return new SquareCollider(32);
    }

    private void pokreniIgru() {
        try {
            String ime = tfIme.getText();
            int health = Integer.parseInt(tfHealth.getText().trim());
            int x = Integer.parseInt(tfX.getText().trim());
            int y = Integer.parseInt(tfY.getText().trim());

            Player p = new Player(ime, health, x, y, napraviKolajder());
            game = new Game(p);
            for (Enemy en : Game.loadEnemiesFromFile("enemies.txt")) {
                game.addEnemy(en);
            }
            game.resolveCollisions();

            taRezultat.setText(game.getReport());
            taRezultat.setCaretPosition(0);

            if (p.isAlive()) {
                JOptionPane.showMessageDialog(this,
                        "Igrač " + p.getName() + " je preživio sa " + p.getHealth() + " HP!",
                        "Kraj igre", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Igrač " + p.getName() + " je poražen!",
                        "Kraj igre", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            game = null;
            JOptionPane.showMessageDialog(this, "Health, X i Y moraju biti cijeli brojevi.",
                    "Greška", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            game = null;
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            game = null;
            JOptionPane.showMessageDialog(this, "Ne mogu da pročitam enemies.txt: " + ex.getMessage(),
                    "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void sacuvaj() {
        if (game == null) {
            JOptionPane.showMessageDialog(this, "Prvo pokrenite igru.", "Upozorenje",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            game.saveToFile("rezultat.txt");
            JOptionPane.showMessageDialog(this, "Rezultat je sačuvan u rezultat.txt");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Greška pri upisu: " + ex.getMessage(),
                    "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameGUI().setVisible(true));
    }
}