// Player.java

public class Player {

    private String name;
    private Monster monster;

    public Player(String name, Monster monster) {
        this.name = name;
        this.monster = monster;
    }

    public String getName() {
        return name;
    }

    public Monster getMonster() {
        return monster;
    }

    public void showInfo() {
        System.out.println("\n===== PLAYER INFO =====");
        System.out.println("Player : " + name);
        System.out.println("Monster: " + monster.getName());
        System.out.println("Health : " + monster.getHealth());
        System.out.println("Attack : " + monster.getAttack());
    }
}