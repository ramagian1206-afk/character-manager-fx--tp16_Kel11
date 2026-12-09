package model;

public class ModelCheck {
    public static void main(String[] args) {
        CharacterManager manager = new CharacterManager();
        System.out.println("Initial total: " + manager.getTotalCharacters());
        System.out.println("Initial avg level: " + manager.getAverageLevel());

        Character c1 = new Character("Arthas", CharacterType.WARRIOR, 10);
        Character c2 = new Character("Jaina", CharacterType.MAGE, 20);

        System.out.println("Add c1: " + manager.addCharacter(c1));
        System.out.println("Add duplicate c1: " + manager.addCharacter(new Character("arthas", CharacterType.ARCHER, 5)));
        System.out.println("Add c2: " + manager.addCharacter(c2));
        System.out.println("Total characters: " + manager.getTotalCharacters());
        System.out.println("Average level: " + manager.getAverageLevel());
    }
}