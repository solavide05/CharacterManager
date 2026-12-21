
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

/**
 * AppTheme mengatur warna, font, dan border
 * yang digunakan pada aplikasi Character Manager.
 */
public final class AppTheme {

    // Mencegah class dibuat menjadi objek
    private AppTheme() {
    }

    // ==============================
    // WARNA UTAMA APLIKASI
    // ==============================

    public static final Color BG_MAIN = new Color(245, 247, 250);
    public static final Color BG_CARD = new Color(255, 255, 255);

    public static final Color TEXT_MAIN = new Color(45, 52, 64);
    public static final Color TEXT_LIGHT = new Color(120, 130, 145);

    public static final Color GOLD = new Color(230, 170, 55);
    public static final Color BORDER_COLOR = new Color(220, 225, 232);

    // ==============================
    // WARNA BERDASARKAN TIPE KARAKTER
    // ==============================

    public static final Color WARRIOR = new Color(220, 75, 75);
    public static final Color MAGE = new Color(125, 90, 210);
    public static final Color ARCHER = new Color(55, 160, 105);
    public static final Color HEALER = new Color(55, 145, 200);

    // ==============================
    // FONT APLIKASI
    // ==============================

    public static final Font FONT_TITLE =
            new Font("SansSerif", Font.BOLD, 24);

    public static final Font FONT_SUBTITLE =
            new Font("SansSerif", Font.PLAIN, 14);

    public static final Font FONT_BODY =
            new Font("Dialog", Font.PLAIN, 14);

    public static final Font FONT_CARD_TITLE =
            new Font("SansSerif", Font.BOLD, 17);

    public static final Font FONT_MONO =
            new Font("Monospaced", Font.PLAIN, 13);

    public static final Font FONT_STAT =
            new Font("Dialog", Font.BOLD, 18);

    // ==============================
    // BORDER APLIKASI
    // ==============================

    public static final Border MAIN_BORDER =
            BorderFactory.createEmptyBorder(20, 20, 20, 20);

    public static final Border CARD_PADDING =
            BorderFactory.createEmptyBorder(15, 15, 15, 15);

    public static final Border EMPTY_BORDER =
            BorderFactory.createEmptyBorder(10, 10, 10, 10);

    public static final Border STAT_BORDER =
            BorderFactory.createEmptyBorder(12, 15, 12, 15);

    // ==============================
    // MENGAMBIL WARNA TIPE KARAKTER
    // ==============================

    public static Color colorFor(CharacterType type) {

        if (type == null) {
            return Color.GRAY;
        }

        return switch (type) {
            case WARRIOR -> WARRIOR;
            case MAGE -> MAGE;
            case ARCHER -> ARCHER;
            case HEALER -> HEALER;
        };
    }

    // ==============================
    // DESKRIPSI TIPE KARAKTER
    // ==============================

    public static String describe(CharacterType type) {

        if (type == null) {
            return "Unknown Character";
        }

        return switch (type) {
            case WARRIOR -> "A strong melee fighter";
            case MAGE -> "A master of magical power";
            case ARCHER -> "A skilled long-range attacker";
            case HEALER -> "A character who supports allies";
        };
    }

    // ==============================
    // BORDER KARTU KARAKTER
    // ==============================

    public static Border cardBorder(CharacterType type) {

        Color characterColor = colorFor(type);

        return BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                        0, 5, 0, 0, characterColor
                ),
                CARD_PADDING
        );
    }
}