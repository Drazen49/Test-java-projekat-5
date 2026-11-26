package igra;

public abstract class GameObject {
    protected int x;
    protected int y;
    protected Collidable collider;

    public GameObject(int x, int y, Collidable collider) {
        if (collider == null) {
            throw new IllegalArgumentException("Kolajder ne smije biti null.");
        }
        this.x = x;
        this.y = y;
        this.collider = collider;
    }

    public abstract String getDisplayName();

    public boolean intersects(GameObject other) {
        return collider.intersects(x, y, other.collider, other.x, other.y);
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public Collidable getCollider() { return collider; }
}