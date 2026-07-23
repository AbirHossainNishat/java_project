public class MonsterFactory {

    public static Monster createMonster(String type) {

        if (type.equalsIgnoreCase("Fire")) {
            return new Monster("Fire Dragon", 100, 25);
        }

        if (type.equalsIgnoreCase("Water")) {
            return new Monster("Water Shark", 110, 20);
        }

        if (type.equalsIgnoreCase("Earth")) {
            return new Monster("Earth Golem", 130, 18);
        }

        return new Monster("Normal Monster", 90, 15);
    }
}
