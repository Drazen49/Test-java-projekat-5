package igra;

import java.io.*;
import java.util.ArrayList;

public class Game {
    private Player player;
    private ArrayList<Enemy> enemies = new ArrayList<>();
    private ArrayList<String> log = new ArrayList<>();

    public Game(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Igrac ne smije biti null.");
        }
        this.player = player;
    }

    public void addEnemy(Enemy e) {
        if (e == null) {
            throw new IllegalArgumentException("Neprijatelj ne smije biti null.");
        }
        enemies.add(e);
        log.add("Dodat neprijatelj: " + e.getDisplayName());
    }

    public boolean checkCollision(Enemy e) {
        return player.intersects(e);
    }

    public void decreaseHealth(int amount) {
        int novi = player.getHealth() - amount;
        if (novi < 0) novi = 0;
        player.setHealth(novi);
    }

    public ArrayList<Enemy> findByType(String type) {
        ArrayList<Enemy> rezultat = new ArrayList<>();
        for (Enemy e : enemies) {
            if (e.getType().equalsIgnoreCase(type.trim())) {
                rezultat.add(e);
            }
        }
        return rezultat;
    }

    public ArrayList<Enemy> collidingWithPlayer() {
        ArrayList<Enemy> rezultat = new ArrayList<>();
        for (Enemy e : enemies) {
            if (checkCollision(e)) {
                rezultat.add(e);
            }
        }
        return rezultat;
    }

    public void resolveCollisions() {
        for (Enemy e : collidingWithPlayer()) {
            if (!player.isAlive()) break;
            int steta = e.attack();
            decreaseHealth(steta);
            log.add(e.getDisplayName() + " napada " + player.getName()
                    + " za " + steta + " stete -> HP=" + player.getHealth());
        }
        if (player.isAlive()) {
            log.add("Igrac " + player.getName() + " je prezivio sa " + player.getHealth() + " HP.");
        } else {
            log.add("Igrac " + player.getName() + " je porazen.");
        }
    }

    public String getReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("STATUS: ").append(player).append("\n\n");
        sb.append("NEPRIJATELJI (").append(enemies.size()).append("):\n");
        for (Enemy e : enemies) sb.append("  ").append(e).append("\n");
        ArrayList<Enemy> sudar = collidingWithPlayer();
        sb.append("\nU KOLIZIJI SA IGRACEM (").append(sudar.size()).append("):\n");
        for (Enemy e : sudar) sb.append("  ").append(e.getDisplayName()).append("\n");
        sb.append("\nLOG:\n");
        for (String s : log) sb.append("  ").append(s).append("\n");
        return sb.toString();
    }

    public static ArrayList<Enemy> loadEnemiesFromFile(String path) throws IOException {
        ArrayList<Enemy> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            br.readLine();
            String linija;
            int broj = 1;
            while ((linija = br.readLine()) != null) {
                broj++;
                if (linija.trim().isEmpty()) continue;
                try {
                    lista.add(parseLine(linija));
                } catch (IllegalArgumentException ex) {
                    throw new IllegalArgumentException("Neispravna linija " + broj + " u fajlu: \""
                            + linija + "\" (" + ex.getMessage() + ")");
                }
            }
        }
        return lista;
    }

    private static Enemy parseLine(String linija) {
        String[] d = linija.split(",");
        if (d.length != 9) {
            throw new IllegalArgumentException("ocekivano 9 vrijednosti, a ima ih " + d.length);
        }
        String tip = d[0].trim();
        String klasa = d[1].trim();
        int damage = Integer.parseInt(d[2].trim());
        int health = Integer.parseInt(d[3].trim());
        int x = Integer.parseInt(d[4].trim());
        int y = Integer.parseInt(d[5].trim());
        String oblik = d[6].trim();
        int w = Integer.parseInt(d[7].trim());
        int h = Integer.parseInt(d[8].trim());

        Collidable kolajder;
        if (oblik.equalsIgnoreCase("rectangle")) {
            kolajder = new RectangleCollider(w, h);
        } else if (oblik.equalsIgnoreCase("square")) {
            if (w != h) throw new IllegalArgumentException("kvadrat mora imati jednake stranice");
            kolajder = new SquareCollider(w);
        } else {
            throw new IllegalArgumentException("nepoznat oblik: " + oblik);
        }

        if (klasa.equalsIgnoreCase("melee")) {
            return new MeleeEnemy(tip, damage, health, x, y, kolajder);
        } else if (klasa.equalsIgnoreCase("boss")) {
            return new BossEnemy(tip, damage, health, x, y, kolajder);
        } else {
            throw new IllegalArgumentException("nepoznata klasa: " + klasa);
        }
    }

    public void saveToFile(String path) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            pw.print(getReport());
        }
    }

    public Player getPlayer() { return player; }
    public ArrayList<Enemy> getEnemies() { return enemies; }
    public ArrayList<String> getLog() { return log; }
}