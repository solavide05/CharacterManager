
package com.unpri.charactermanager.model;

import java.util.ArrayList;

/**
 * Class CharacterManager digunakan untuk mengelola kumpulan karakter.
 * Class ini menyediakan fitur menambah, mencari, menghapus,
 * menghitung, dan menganalisis data karakter.
 *
 * @author Sola Vide Br Surbakti
 */
public class CharacterManager {

    private final ArrayList<Character> characterList;

    /**
     * Membuat objek CharacterManager dengan daftar karakter kosong.
     */
    public CharacterManager() {
        characterList = new ArrayList<>();
    }

    /**
     * Menambahkan karakter baru ke dalam daftar.
     * Nama karakter duplikat tidak diperbolehkan.
     *
     * @param character karakter yang akan ditambahkan
     * @return true jika berhasil ditambahkan, false jika gagal
     */
    public boolean addCharacter(Character character) {

        if (character == null) {
            return false;
        }

        if (findByName(character.getName()) != null) {
            System.out.println("Karakter " + character.getName()
                    + " sudah ada. Penambahan ditolak.");
            return false;
        }

        characterList.add(character);

        System.out.println("Karakter " + character.getName()
                + " berhasil ditambahkan.");

        return true;
    }

    /**
     * Mencari karakter berdasarkan nama.
     *
     * @param name nama karakter yang dicari
     * @return objek Character jika ditemukan, atau null jika tidak ditemukan
     */
    public Character findByName(String name) {

        if (name == null) {
            return null;
        }

        for (Character character : characterList) {
            if (character.getName().equals(name)) {
                return character;
            }
        }

        return null;
    }

    /**
     * Menghapus karakter berdasarkan nama.
     *
     * @param name nama karakter yang akan dihapus
     * @return true jika berhasil dihapus, false jika tidak ditemukan
     */
    public boolean removeCharacter(String name) {

        Character character = findByName(name);

        if (character == null) {
            System.out.println("Karakter " + name + " tidak ditemukan.");
            return false;
        }

        characterList.remove(character);

        System.out.println("Karakter " + name + " berhasil dihapus.");

        return true;
    }

    /**
     * Menghitung jumlah karakter yang tersimpan.
     *
     * @return jumlah karakter dalam daftar
     */
    public int getTotalCharacters() {
        return characterList.size();
    }

    /**
     * Mengembalikan salinan daftar karakter.
     * Perubahan pada daftar hasil tidak memengaruhi daftar asli.
     *
     * @return salinan ArrayList yang berisi seluruh karakter
     */
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characterList);
    }

    /**
     * Menghitung rata-rata level seluruh karakter.
     *
     * @return rata-rata level atau 0 jika daftar kosong
     */
    public double getAverageLevel() {

        if (characterList.isEmpty()) {
            return 0.0;
        }

        int totalLevel = 0;

        for (Character character : characterList) {
            totalLevel += character.getLevel();
        }

        return (double) totalLevel / characterList.size();
    }

    /**
     * Mencari seluruh karakter berdasarkan tipe.
     *
     * @param type tipe karakter yang dicari
     * @return ArrayList berisi karakter dengan tipe yang sesuai,
     *         atau daftar kosong jika tidak ditemukan
     */
    public ArrayList<Character> findByType(CharacterType type) {

        ArrayList<Character> result = new ArrayList<>();

        if (type == null) {
            return result;
        }

        for (Character character : characterList) {
            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    /**
     * Mencari karakter dengan attack power tertinggi.
     *
     * @return karakter dengan attack power tertinggi,
     *         atau null jika daftar kosong
     */
    public Character findStrongest() {

        if (characterList.isEmpty()) {
            return null;
        }

        Character strongest = characterList.get(0);

        for (Character character : characterList) {
            if (character.getAttackPower()
                    > strongest.getAttackPower()) {
                strongest = character;
            }
        }

        return strongest;
    }
}
