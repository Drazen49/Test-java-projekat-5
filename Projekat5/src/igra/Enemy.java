package igra;

public abstract class Enemy extends GameObject implements Attacker {
    protected String type;
    protected int damage;
    protected int health;

    public Enemy(String type, int damage, int health, int x, int y, Collidable collider) {
        super(x, y, collider);
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Tip neprijatelja ne smije biti prazan.");
        }
        if (damage < 0) {
            throw new IllegalArgumentException("Damage ne smije biti negativan.");
        }
        if (health < 0 || health > 100) {
            throw new IllegalArgumentException("Health neprijatelja mora biti u opsegu [0, 100].");
        }
        this.type = type.trim();
        this.damage = damage;
        this.health = health;
    }

    public String getType() { return type; }
    public int getDamage() { return damage; }
    public int getHealth() { return health; }

    @Override
    public String getDisplayName() { return type; }
}