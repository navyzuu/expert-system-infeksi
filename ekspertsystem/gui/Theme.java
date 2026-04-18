package ekspertsystem.gui;

import java.awt.*;

public class Theme {
    // Primary colors
    public static final Color BG_DARK        = new Color(15, 20, 35);
    public static final Color BG_CARD        = new Color(22, 30, 50);
    public static final Color BG_PANEL       = new Color(28, 38, 60);
    public static final Color BG_INPUT       = new Color(35, 47, 75);

    public static final Color ACCENT_CYAN    = new Color(0, 212, 255);
    public static final Color ACCENT_BLUE    = new Color(64, 150, 255);
    public static final Color ACCENT_GREEN   = new Color(46, 213, 115);
    public static final Color ACCENT_RED     = new Color(255, 71, 87);
    public static final Color ACCENT_ORANGE  = new Color(255, 165, 2);
    public static final Color ACCENT_PURPLE  = new Color(162, 95, 255);

    public static final Color TEXT_PRIMARY   = new Color(230, 240, 255);
    public static final Color TEXT_SECONDARY = new Color(140, 160, 200);
    public static final Color TEXT_MUTED     = new Color(80, 100, 140);

    public static final Color BORDER_COLOR   = new Color(45, 60, 90);
    public static final Color BORDER_ACTIVE  = new Color(0, 212, 255);

    // Disease colors
    public static final Color COLOR_INFLUENZA  = new Color(255, 85, 85);
    public static final Color COLOR_DBD        = new Color(220, 40, 40);
    public static final Color COLOR_DIABETES   = new Color(255, 140, 0);
    public static final Color COLOR_HIPERTENSI = new Color(150, 80, 240);
    public static final Color COLOR_UNKNOWN    = new Color(100, 120, 150);

    // Fonts
    public static final Font FONT_TITLE    = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_BODY     = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_SMALL    = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_MONO     = new Font("Consolas", Font.PLAIN, 12);
    public static final Font FONT_LABEL    = new Font("Segoe UI", Font.BOLD, 12);

    public static Color getDiseaseColor(ekspertsystem.model.Disease d) {
        if (d == null) return COLOR_UNKNOWN;
        switch (d) {
            case INFLUENZA: return COLOR_INFLUENZA;
            case DEMAM_BERDARAH: return COLOR_DBD;
            case DIABETES: return COLOR_DIABETES;
            case HIPERTENSI: return COLOR_HIPERTENSI;
            default: return COLOR_UNKNOWN;
        }
    }
}