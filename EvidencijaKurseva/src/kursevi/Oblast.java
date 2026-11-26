package kursevi;

public enum Oblast {
    INFORMATIKA, MATEMATIKA, ELEKTROTEHNIKA;

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}