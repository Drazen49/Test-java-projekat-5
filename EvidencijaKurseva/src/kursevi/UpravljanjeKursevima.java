package kursevi;

import java.io.*;
import java.util.*;

public class UpravljanjeKursevima {
    private String putanja;
    private ArrayList<Kurs> kursevi = new ArrayList<>();

    public UpravljanjeKursevima(String putanja) throws IOException {
        this.putanja = putanja;
        ucitajIzFajla();
    }

    public void ucitajIzFajla() throws IOException {
        kursevi.clear();
        File f = new File(putanja);
        if (!f.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linija;
            while ((linija = br.readLine()) != null) {
                if (!linija.trim().isEmpty()) {
                    kursevi.add(Kurs.fromFileLine(linija));
                }
            }
        }
    }

    public void sacuvajUFajl() throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(putanja))) {
            for (Kurs k : kursevi) {
                pw.println(k.toFileLine());
            }
        }
    }

    public boolean postojiKurs(String naziv) {
        for (Kurs k : kursevi) {
            if (k.getNaziv().equalsIgnoreCase(naziv.trim())) {
                return true;
            }
        }
        return false;
    }

    public boolean dodajKurs(Kurs k) throws IOException {
        if (postojiKurs(k.getNaziv())) {
            return false;
        }
        kursevi.add(k);
        sacuvajUFajl();
        return true;
    }

    public void obrisiKurs(int indeks) throws IOException {
        if (indeks < 0 || indeks >= kursevi.size()) {
            throw new IllegalArgumentException("Nije izabran ispravan kurs.");
        }
        kursevi.remove(indeks);
        sacuvajUFajl();
    }

    public List<String> top3Mentora() {
        HashMap<String, Integer> brojac = new HashMap<>();
        for (Kurs k : kursevi) {
            brojac.put(k.getMentor(), brojac.getOrDefault(k.getMentor(), 0) + 1);
        }
        ArrayList<Map.Entry<String, Integer>> lista = new ArrayList<>(brojac.entrySet());
        lista.sort((a, b) -> b.getValue() - a.getValue());

        List<String> rezultat = new ArrayList<>();
        for (int i = 0; i < lista.size() && i < 3; i++) {
            rezultat.add(lista.get(i).getKey() + " - " + lista.get(i).getValue() + " kurs(a)");
        }
        return rezultat;
    }

    public ArrayList<Kurs> getKursevi() {
        return kursevi;
    }
}