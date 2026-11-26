package igra;

public class SquareCollider implements Collidable {
    private int sirina;

    public SquareCollider(int sirina) {
        if (sirina <= 0) {
            throw new IllegalArgumentException("Sirina kvadrata mora biti > 0.");
        }
        this.sirina = sirina;
    }

    @Override
    public int getWidth() { return sirina; }

    @Override
    public int getHeight() { return sirina; }

    @Override
    public String toString() { return "Kvadrat " + sirina + "x" + sirina; }
}