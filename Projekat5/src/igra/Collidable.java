package igra;

public interface Collidable {
    int getWidth();
    int getHeight();

    default boolean intersects(int x1, int y1, Collidable other, int x2, int y2) {
        return x1 < x2 + other.getWidth()
            && x1 + getWidth() > x2
            && y1 < y2 + other.getHeight()
            && y1 + getHeight() > y2;
    }
}