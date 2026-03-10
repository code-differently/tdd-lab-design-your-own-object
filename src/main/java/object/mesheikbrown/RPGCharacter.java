package object.mesheikbrown;

public class RPGCharacter {
    private String name;
    private int health;
    private int maxHealth;
    private int level;
    private int mana;
    private boolean alive;

    //The constructor runs when a new RPGCharacter object is created.
    //It sets all the starting values for the character.
    //It also checks if the values are valid using validation rules.
    public RPGCharacter(String name, int health, int maxHealth, int level, int mana, boolean alive){
        this.name = name;
        this.health = health;
        this.maxHealth = maxHealth;
        this.level = level;
        this.mana = mana;
        this.alive = alive;

        // Validation: name cannot be empty
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }

        // Validation: max health must be positive
        if (maxHealth <= 0) {
            throw new IllegalArgumentException("Max health must be greater than 0.");
        }

        // Validation: health must be between 0 and maxHealth
        if (health < 0 || health > maxHealth) {
            throw new IllegalArgumentException("Health must be between 0 and maxHealth.");
        }

        // Validation: level must be at least 1
        if (level <= 0) {
            throw new IllegalArgumentException("Level must be greater than 0.");
        }

        // Validation: mana cannot be negative
        if (mana < 0) {
            throw new IllegalArgumentException("Mana cannot be negative.");
        }

    }

    //Getters and Setters
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getHealth() {
        return health;
    }
    public void setHealth(int health) {
        this.health = health;
    }
    public int getMaxHealth() {
        return maxHealth;
    }
    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }
    public int getLevel() {
        return level;
    }
    public void setLevel(int level) {
        this.level = level;
    }
    public int getMana() {
        return mana;
    }
    public void setMana(int mana) {
        this.mana = mana;
    }
    public boolean isAlive() {
        return alive;
    }
    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    // Custom Method 1
    public void takeDamage(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Damage must be greater than 0.");
        }

        health -= amount;

        if (health <= 0) {
            health = 0;
            alive = false;
        }
    }

    // Custom Method 2
    public void heal(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Heal amount must be greater than 0.");
        }

        if (!alive) {
            return;
        }

        health += amount;

        if (health > maxHealth) {
            health = maxHealth;
        }
    }

    // Custom Method 3
    public void levelUp() {

        level++;
        maxHealth += 10;
        mana += 5;

        health = maxHealth;
    }

}//ends class
