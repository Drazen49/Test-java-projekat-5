package igra;

public class Player extends GameObject {
    private String name;
    private int health;

    public Player(String name, int health, int x, int y, Collidable collider) {
        super(x, y, collider);
        setName(name);
        setHealth(health);
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Ime igraca ne smije biti prazno.");
        }
        StringBuilder sb = new StringBuilder();
        for (String rijec : name.trim().split("\\s+")) {
            sb.append(Character.toUpperCase(rijec.charAt(0)))
              .append(rijec.substring(1))
              .append(" ");
        }
        this.name = sb.toString().trim();
    }

    public void setHealth(int health) {
        if (health < 0 || health > 100) {
            throw new IllegalArgumentException("Health mora biti u opsegu [0, 100].");
        }
        this.health = health;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public boolean isAlive() { return health > 0; }

    @Override
    public String getDisplayName() { return name; }

    @Override
    public String toString() {
        return "Player[" + name + "] @ (" + x + "," + y + ") HP=" + health;
    }
}