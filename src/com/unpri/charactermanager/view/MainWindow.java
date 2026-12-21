
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

public class MainWindow extends JFrame {

    // KONSTANTA BATAS LEVEL
    private static final int MIN_LEVEL = 1;
    private static final int MAX_LEVEL = 99;
    private static final int HIGH_LEVEL_THRESHOLD = 5;

    // DATA KARAKTER
    private final ArrayList<Character> characterList;
    private final double averageLevel;

    public MainWindow(
            ArrayList<Character> characterList,
            double averageLevel
    ) {
        super("Character Manager v0.4");

        // VALIDASI DATA
        if (characterList == null) {
            throw new IllegalArgumentException(
                    "Daftar karakter tidak boleh null."
            );
        }

        if (!Double.isFinite(averageLevel) || averageLevel < 0) {
            throw new IllegalArgumentException(
                    "Rata-rata level tidak valid."
            );
        }

        this.characterList = new ArrayList<>(characterList);
        this.averageLevel = averageLevel;

        // VALIDASI LEVEL KARAKTER
        for (Character character : this.characterList) {
            validateCharacter(character);
        }

        initComponents();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(650, 550));

        // MENGATUR UKURAN JENDELA
        pack();
        setLocationRelativeTo(null);
        setResizable(true);

        // TOOLTIP JENDELA
        getRootPane().setToolTipText(
                "Dashboard Character Manager"
        );
    }

    /**
     * Memvalidasi data karakter dan batas level.
     */
    private void validateCharacter(Character character) {

        if (character == null) {
            throw new IllegalArgumentException(
                    "Data karakter tidak boleh null."
            );
        }

        if (character.getLevel() < MIN_LEVEL
                || character.getLevel() > MAX_LEVEL) {
            throw new IllegalArgumentException(
                    "Level karakter harus berada antara "
                    + MIN_LEVEL + " sampai " + MAX_LEVEL
            );
        }
    }

    /**
     * Membuat seluruh komponen dashboard.
     */
    private void initComponents() {

        // PANEL UTAMA
        JPanel mainPanel = new JPanel(
                new BorderLayout(0, 18)
        );

        mainPanel.setBackground(AppTheme.BG_MAIN);
        mainPanel.setBorder(AppTheme.MAIN_BORDER);
        mainPanel.setOpaque(true);

        // HEADER
        JPanel headerPanel = new JPanel();

        headerPanel.setLayout(
                new BoxLayout(
                        headerPanel,
                        BoxLayout.Y_AXIS
                )
        );

        headerPanel.setBackground(AppTheme.BG_MAIN);
        headerPanel.setOpaque(true);

        JLabel titleLabel = new JLabel(
                "CHARACTER MANAGER"
        );

        titleLabel.setFont(AppTheme.FONT_TITLE);
        titleLabel.setForeground(AppTheme.GOLD);
        titleLabel.setOpaque(false);

        titleLabel.setToolTipText(
                "Judul aplikasi Character Manager"
        );

        JLabel subtitleLabel = new JLabel(
                "Dashboard Karakter - TP10 Sprint #4"
        );

        subtitleLabel.setFont(AppTheme.FONT_SUBTITLE);
        subtitleLabel.setForeground(AppTheme.TEXT_MAIN);
        subtitleLabel.setOpaque(false);

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createVerticalStrut(7));
        headerPanel.add(subtitleLabel);

        // DAFTAR KARAKTER
        JPanel listPanel = new JPanel();

        listPanel.setLayout(
                new BoxLayout(
                        listPanel,
                        BoxLayout.Y_AXIS
                )
        );

        listPanel.setBackground(AppTheme.BG_MAIN);
        listPanel.setOpaque(true);

        JLabel listTitle = new JLabel(
                "DAFTAR KARAKTER (" + characterList.size() + ")"
        );

        listTitle.setFont(AppTheme.FONT_CARD_TITLE);
        listTitle.setForeground(AppTheme.TEXT_LIGHT);
        listTitle.setOpaque(false);

        listPanel.add(listTitle);
        listPanel.add(Box.createVerticalStrut(15));

        for (Character character : characterList) {
            listPanel.add(createCharacterCard(character));
            listPanel.add(Box.createVerticalStrut(12));
        }

        // SCROLL PANE
        JScrollPane scrollPane = new JScrollPane(listPanel);

        scrollPane.setBorder(AppTheme.EMPTY_BORDER);
        scrollPane.setBackground(AppTheme.BG_MAIN);
        scrollPane.getViewport().setBackground(AppTheme.BG_MAIN);

        scrollPane.setOpaque(true);
        scrollPane.getViewport().setOpaque(true);

        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        scrollPane.setToolTipText(
                "Gulir untuk melihat seluruh karakter"
        );

        // STATISTIK
        JPanel statisticsPanel = new JPanel(
                new BorderLayout()
        );

        statisticsPanel.setBackground(AppTheme.BG_CARD);
        statisticsPanel.setBorder(AppTheme.STAT_BORDER);
        statisticsPanel.setOpaque(true);

        JLabel statisticsLabel = new JLabel(
                "RATA-RATA LEVEL     "
                + String.format("%.2f", averageLevel)
        );

        statisticsLabel.setFont(AppTheme.FONT_STAT);
        statisticsLabel.setForeground(AppTheme.GOLD);
        statisticsLabel.setOpaque(false);

        statisticsLabel.setBorder(
                BorderFactory.createEmptyBorder(2, 0, 2, 0)
        );

        JLabel footerLabel = new JLabel(
                "Statistik dihitung dari seluruh karakter"
        );

        footerLabel.setFont(AppTheme.FONT_BODY);
        footerLabel.setForeground(AppTheme.TEXT_MAIN);
        footerLabel.setOpaque(false);

        JPanel statisticsContent = new JPanel();

        statisticsContent.setLayout(
                new BoxLayout(
                        statisticsContent,
                        BoxLayout.Y_AXIS
                )
        );

        statisticsContent.setOpaque(false);

        statisticsContent.add(statisticsLabel);
        statisticsContent.add(Box.createVerticalStrut(6));
        statisticsContent.add(footerLabel);

        statisticsPanel.add(
                statisticsContent,
                BorderLayout.CENTER
        );

        // PROPERTI TAMBAHAN
        statisticsPanel.setEnabled(true);
        scrollPane.setEnabled(true);
        listPanel.setEnabled(true);

        statisticsLabel.setToolTipText(
                "Rata-rata level seluruh karakter"
        );

        // SUSUNAN UTAMA
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(statisticsPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    /**
     * Membuat kartu karakter berdasarkan data karakter.
     *
     * @param character karakter yang akan ditampilkan
     * @return panel kartu karakter
     */
    private JPanel createCharacterCard(Character character) {

        // VALIDASI KARAKTER
        validateCharacter(character);

        // PANEL KARTU
        JPanel card = new JPanel(
                new BorderLayout(12, 5)
        );

        card.setBackground(AppTheme.BG_CARD);

        card.setBorder(
                AppTheme.cardBorder(character.getType())
        );

        card.setOpaque(true);

        card.setPreferredSize(
                new Dimension(650, 85)
        );

        card.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 90)
        );

        // TOOLTIP KARTU
        String detailTooltip =
                character.getName()
                + " | Level: " + character.getLevel()
                + " | HP: " + character.getHitPoints()
                + " | ATK: " + character.getAttackPower();

        card.setToolTipText(detailTooltip);

        // NAMA KARAKTER
        JLabel nameLabel = new JLabel(
                character.getName()
        );

        nameLabel.setFont(AppTheme.FONT_BODY);
        nameLabel.setForeground(AppTheme.TEXT_LIGHT);
        nameLabel.setOpaque(false);

        nameLabel.setToolTipText(detailTooltip);

        // LEVEL TINGGI
        if (character.getLevel() >= HIGH_LEVEL_THRESHOLD) {

            nameLabel.setForeground(AppTheme.GOLD);

            nameLabel.setFont(
                    AppTheme.FONT_CARD_TITLE
            );
        }

        // TIPE KARAKTER
        JLabel typeLabel = new JLabel(
                "Tipe: " + character.getType()
        );

        typeLabel.setFont(AppTheme.FONT_BODY);

        typeLabel.setForeground(
                AppTheme.colorFor(character.getType())
        );

        typeLabel.setOpaque(false);

        typeLabel.setToolTipText(
                AppTheme.describe(character.getType())
        );

        // PANEL BAGIAN KIRI
        JPanel leftPanel = new JPanel();

        leftPanel.setLayout(
                new BoxLayout(
                        leftPanel,
                        BoxLayout.Y_AXIS
                )
        );

        leftPanel.setOpaque(false);

        leftPanel.add(nameLabel);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(typeLabel);

        // DETAIL KARAKTER
        JLabel detailLabel = new JLabel(
                "<html><div style='text-align:right;'>"
                + "LEVEL " + character.getLevel()
                + "<br>HP: " + character.getHitPoints()
                + " &nbsp; | &nbsp; ATK: "
                + character.getAttackPower()
                + "</div></html>"
        );

        detailLabel.setFont(AppTheme.FONT_MONO);
        detailLabel.setForeground(AppTheme.TEXT_MAIN);

        detailLabel.setHorizontalAlignment(
                SwingConstants.RIGHT
        );

        detailLabel.setOpaque(false);

        detailLabel.setToolTipText(detailTooltip);

        // BORDER DETAIL
        detailLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        0, 5, 0, 0
                )
        );

        // AKSESIBILITAS
        card.getAccessibleContext().setAccessibleDescription(
                "Karakter " + character.getName()
                + ", role " + character.getType()
                + ", level " + character.getLevel()
        );

        // STATUS KOMPONEN
        card.setEnabled(true);
        nameLabel.setEnabled(true);
        typeLabel.setEnabled(true);
        detailLabel.setEnabled(true);

        // MENAMBAHKAN KOMPONEN KE KARTU
        card.add(leftPanel, BorderLayout.CENTER);
        card.add(detailLabel, BorderLayout.EAST);

        return card;
    }
}
