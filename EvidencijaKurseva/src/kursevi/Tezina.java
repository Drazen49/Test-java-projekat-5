package kursevi;

public enum Tezina {
    OSNOVNI, SREDNJI, NAPREDNI;

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}