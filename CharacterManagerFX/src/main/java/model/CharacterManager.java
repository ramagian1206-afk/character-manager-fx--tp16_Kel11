package model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CharacterManager {

    private final List<Character> characters;

    public CharacterManager() {
        this.characters = new ArrayList<>();
    }

    // Memeriksa apakah nama kosong atau melebihi 20 karakter
    public boolean validateName(String name) {
        return name != null
                && !name.trim().isEmpty()
                && name.trim().length() <= 20;
    }

    // Memeriksa nama duplikat
    public boolean isNameTaken(String name) {
        if (name == null) {
            return false;
        }

        String trimmed = name.trim();

        for (Character c : characters) {
            if (c.getName().equalsIgnoreCase(trimmed)) {
                return true;
            }
        }

        return false;
    }

    // Menambahkan karakter
    public boolean addCharacter(Character character) {
        if (character == null || isNameTaken(character.getName())) {
            return false;
        }

        characters.add(character);
        return true;
    }

    // Mengambil semua karakter
    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    // Mencari karakter berdasarkan role
    public List<Character> findByType(CharacterType type) {
        if (type == null) {
            return getAllCharacters();
        }

        return characters.stream()
                .filter(character -> character.getType() == type)
                .collect(Collectors.toList());
    }

    // Menghapus karakter berdasarkan nama
    public boolean removeCharacter(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        return characters.removeIf(
                character -> character.getName().equalsIgnoreCase(name.trim())
        );
    }

    public int getTotalCharacters() {
        return characters.size();
    }

    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0;
        }

        int totalLevel = 0;

        for (Character c : characters) {
            totalLevel += c.getLevel();
        }

        return (double) totalLevel / characters.size();
    }
}