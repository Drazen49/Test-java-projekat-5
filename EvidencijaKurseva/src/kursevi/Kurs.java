package kursevi;

public class Kurs {
    private String naziv;
    private Tezina tezina;
    private Oblast oblast;
    private int trajanje;
    private String mentor;

    public Kurs(String naziv, Tezina tezina, Oblast oblast, int trajanje, String mentor) {
        if (naziv == null || naziv.trim().isEmpty()) {
            throw new IllegalArgumentException("Naziv kursa ne smije biti prazan.");
        }
        if (mentor == null || mentor.trim().isEmpty()) {
            throw new IllegalArgumentException("Mentor ne smije biti prazan.");
        }
        if (trajanje <= 0) {
            throw new IllegalArgumentException("Trajanje mora biti veće od 0.");
        }
        if (tezina == null || oblast == null) {
            throw new IllegalArgumentException("Težina i oblast moraju biti izabrani.");
        }
        this.naziv = naziv.trim();
        this.tezina = tezina;
        this.oblast = oblast;
        this.trajanje = trajanje;
        this.mentor = mentor.trim();
    }

    public String getNaziv() { return naziv; }
    public Tezina getTezina() { return tezina; }
    public Oblast getOblast() { return oblast; }
    public int getTrajanje() { return trajanje; }
    public String getMentor() { return mentor; }

    public String toFileLine() {
        return naziv + ";" + tezina.name() + ";" + oblast.name() + ";" + trajanje + ";" + mentor;
    }

    public static Kurs fromFileLine(String linija) {
        String[] d = linija.split(";");
        if (d.length != 5) {
            throw new IllegalArgumentException("Neispravna linija: " + linija);
        }
        return new Kurs(d[0],
                Tezina.valueOf(d[1].trim()),
                Oblast.valueOf(d[2].trim()),
                Integer.parseInt(d[3].trim()),
                d[4]);
    }

    @Override
    public String toString() {
        return naziv + " (" + tezina + ", " + oblast + ", " + trajanje + "h, " + mentor + ")";
    }
}