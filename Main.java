// Main.java

public class Main {

    public static void main(String[] args) {

        // Singleton Pattern
        Settings settings = Settings.getInstance();

        System.out.println("=================================");
        System.out.println("     " + settings.getGameTitle());
        System.out.println("=================================");

        // Factory Pattern
        Monster fireMonster = MonsterFactory.createMonster("Fire");

        // Prototype Pattern
        Monster enemyMonster = fireMonster.clone();

        // চাইলে শত্রুর জন্য নতুন Monster বানাতে পারেন
        enemyMonster = MonsterFactory.createMonster("Earth");

        // Player তৈরি
        Player player = new Player("Hero", fireMonster);

        // Player Info
        player.showInfo();

        System.out.println("\nEnemy Monster");
        System.out.println("Name   : " + enemyMonster.getName());
        System.out.println("Health : " + enemyMonster.getHealth());
        System.out.println("Attack : " + enemyMonster.getAttack());

        // Battle শুরু
        Battle battle = new Battle();
        battle.fight(player, enemyMonster);

        System.out.println("\n===== GAME OVER =====");
    }
}

git init
git add README.md
git commit -m "first commit"
git branch -M main
git remote add origin https://github.com/AbirHossainNishat/java_project.git
git push -u origin main