package kursevi;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.List;

public class EvidencijaKursevaGUI extends JFrame {
    private JTextField tfNaziv = new JTextField(15);
    private JComboBox<Tezina> cbTezina = new JComboBox<>(Tezina.values());
    private JComboBox<Oblast> cbOblast = new JComboBox<>(Oblast.values());
    private JTextField tfTrajanje = new JTextField(15);
    private JTextField tfMentor = new JTextField(15);

    private DefaultListModel<Kurs> modelListe = new DefaultListModel<>();
    private JList<Kurs> listaKurseva = new JList<>(modelListe);

    private JButton btnDodaj = new JButton("Dodaj kurs");
    private JButton btnObrisi = new JButton("Obriši kurs");
    private JButton btnTop3 = new JButton("Top 3 vodeća mentora");

    private UpravljanjeKursevima upravljanje;

    public EvidencijaKursevaGUI() {
        super("Evidencija kurseva");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        try {
            upravljanje = new UpravljanjeKursevima("Kursevi.txt");
        } catch (IOException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(null, "Greška pri čitanju fajla: " + ex.getMessage());
            System.exit(1);
        }

        JPanel forma = new JPanel(new GridBagLayout());
        forma.setBorder(BorderFactory.createTitledBorder("Unos kursa"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;

        String[] labele = {"Naziv:", "Težina:", "Oblast:", "Trajanje (h):", "Mentor:"};
        JComponent[] polja = {tfNaziv, cbTezina, cbOblast, tfTrajanje, tfMentor};
        for (int i = 0; i < labele.length; i++) {
            c.gridx = 0; c.gridy = i; c.weightx = 0;
            forma.add(new JLabel(labele[i]), c);
            c.gridx = 1; c.weightx = 1;
            forma.add(polja[i], c);
        }

        JPanel dugmad = new JPanel(new GridLayout(3, 1, 10, 10));
        dugmad.add(btnDodaj);
        dugmad.add(btnObrisi);
        dugmad.add(btnTop3);

        JPanel lijevo = new JPanel(new BorderLayout(10, 10));
        lijevo.add(forma, BorderLayout.CENTER);
        lijevo.add(dugmad, BorderLayout.SOUTH);

        listaKurseva.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(listaKurseva);
        scroll.setBorder(BorderFactory.createTitledBorder("Lista kurseva"));

        JPanel glavni = new JPanel(new GridLayout(1, 2, 15, 0));
        glavni.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        glavni.add(lijevo);
        glavni.add(scroll);
        setContentPane(glavni);

        btnDodaj.addActionListener(e -> dodajKurs());
        btnObrisi.addActionListener(e -> obrisiKurs());
        btnTop3.addActionListener(e -> prikaziTop3());

        osvjeziListu();
        setSize(900, 450);
        setLocationRelativeTo(null);
    }

    private void osvjeziListu() {
        modelListe.clear();
        for (Kurs k : upravljanje.getKursevi()) {
            modelListe.addElement(k);
        }
    }

    private void dodajKurs() {
        try {
            int trajanje = Integer.parseInt(tfTrajanje.getText().trim());
            Kurs k = new Kurs(tfNaziv.getText(),
                    (Tezina) cbTezina.getSelectedItem(),
                    (Oblast) cbOblast.getSelectedItem(),
                    trajanje,
                    tfMentor.getText());

            if (!upravljanje.dodajKurs(k)) {
                JOptionPane.showMessageDialog(this, "Kurs sa nazivom \"" + k.getNaziv() + "\" već postoji!",
                        "Upozorenje", JOptionPane.WARNING_MESSAGE);
                return;
            }
            osvjeziListu();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Trajanje mora biti cijeli broj.",
                    "Greška", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Greška pri upisu u fajl: " + ex.getMessage(),
                    "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void obrisiKurs() {
        int indeks = listaKurseva.getSelectedIndex();
        if (indeks == -1) {
            JOptionPane.showMessageDialog(this, "Izaberite kurs iz liste.");
            return;
        }
        int odgovor = JOptionPane.showConfirmDialog(this,
                "Da li ste sigurni da želite da obrišete kurs:\n" + listaKurseva.getSelectedValue() + "?",
                "Potvrda brisanja", JOptionPane.YES_NO_OPTION);
        if (odgovor != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            upravljanje.obrisiKurs(indeks);
            osvjeziListu();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Greška pri upisu u fajl: " + ex.getMessage(),
                    "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void prikaziTop3() {
        List<String> top = upravljanje.top3Mentora();
        if (top.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nema unesenih kurseva.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < top.size(); i++) {
            sb.append(i + 1).append(". ").append(top.get(i)).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString(), "Top 3 vodeća mentora",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EvidencijaKursevaGUI().setVisible(true));
    }
}