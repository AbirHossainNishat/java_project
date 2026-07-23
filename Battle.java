// Battle.java

public class Battle {

    public void fight(Player player, Monster enemy) {

        SoundPlayer sound = new SoundAdapter();
        sound.playSound();

        Monster hero = player.getMonster();

        System.out.println("\n===== BATTLE START =====");

        while (hero.getHealth() > 0 && enemy.getHealth() > 0) {

            enemy.takeDamage(hero.getAttack());

            System.out.println(hero.getName()
                    + " attacks "
                    + enemy.getName());

            System.out.println(enemy.getName()
                    + " HP : "
                    + enemy.getHealth());

            if (enemy.getHealth() <= 0) {
                break;
            }

            hero.takeDamage(enemy.getAttack());

            System.out.println(enemy.getName()
                    + " attacks "
                    + hero.getName());

            System.out.println(hero.getName()
                    + " HP : "
                    + hero.getHealth());

            System.out.println("----------------------");
        }

        if (hero.getHealth() > 0) {
            System.out.println("\n🎉 " + player.getName() + " Wins!");
        } else {
            System.out.println("\n💀 " + enemy.getName() + " Wins!");
        }
    }
}