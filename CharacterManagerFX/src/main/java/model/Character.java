package model;

public class Character {
    private final String name;
    private final CharacterType type;
    private final int level;

    public Character(String name, CharacterType type, int level) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama karakter tidak boleh kosong.");
        }
        if (type == null) {
            throw new IllegalArgumentException("Tipe/role karakter tidak boleh kosong.");
        }
        if (level < 1 || level > 99) {
            throw new IllegalArgumentException("Level karakter harus berada di antara 1 sampai 99.");
        }
        this.name = name.trim();
        this.type = type;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public CharacterType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public int getHitPoints() {
        switch (type) {
            case WARRIOR:
                return 120 + (level * 15);
            case MAGE:
                return 80 + (level * 8);
            case ARCHER:
                return 100 + (level * 12);
            default:
                return 100 + (level * 10);
        }
    }

    public int getAttackPower() {
        switch (type) {
            case WARRIOR:
                return 15 + (level * 3);
            case MAGE:
                return 25 + (level * 5);
            case ARCHER:
                return 20 + (level * 4);
            default:
                return 10 + (level * 2);
        }
    }
}