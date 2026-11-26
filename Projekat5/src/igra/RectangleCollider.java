package igra;

public class RectangleCollider implements Collidable {
    private int width;
    private int height;

    public RectangleCollider(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Sirina i visina kolajdera moraju biti > 0.");
        }
        this.width = width;
        this.height = height;
    }

    @Override
    public int getWidth() { return width; }

    @Override
    public int getHeight() { return height; }

    @Override
    public String toString() { return "Pravougaonik " + width + "x" + height; }
}