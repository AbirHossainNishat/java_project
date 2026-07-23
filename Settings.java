public class Settings {

    private static Settings instance;

    private String gameTitle;
    private int maxHealth;

    private Settings() {
        gameTitle = "Monster Battle";
        maxHealth = 100;
    }

    public static Settings getInstance() {
        if (instance == null) {
            instance = new Settings();
        }
        return instance;
    }

    public String getGameTitle() {
        return gameTitle;
    }

    public int getMaxHealth() {
        return maxHealth;
    }
}