package ekspertsystem.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Sistem Pakar Diagnosa Penyakit");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 780);
        setMinimumSize(new Dimension(950, 650));
        setLocationRelativeTo(null);

        setupLookAndFeel();
        buildUI();
    }

    private void setupLookAndFeel() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ignored) {}
        }

        UIManager.put("control",               Theme.BG_PANEL);
        UIManager.put("nimbusBase",            Theme.BG_CARD);
        UIManager.put("nimbusFocus",           Theme.ACCENT_CYAN);
        UIManager.put("nimbusBlueGrey",        Theme.BG_INPUT);
        UIManager.put("nimbusLightBackground", Theme.BG_INPUT);
        UIManager.put("text",                  Theme.TEXT_PRIMARY);
        UIManager.put("Panel.background",      Theme.BG_DARK);
        UIManager.put("ScrollPane.background", Theme.BG_DARK);
        UIManager.put("Viewport.background",   Theme.BG_DARK);
        UIManager.put("TextArea.background",   Theme.BG_INPUT);
        UIManager.put("TextArea.foreground",   Theme.TEXT_SECONDARY);
        UIManager.put("Button.background",     Theme.BG_INPUT);
        UIManager.put("Button.foreground",     Theme.TEXT_PRIMARY);
        UIManager.put("SplitPane.background",  Theme.BG_DARK);
        UIManager.put("SplitPaneDivider.background", Theme.BORDER_COLOR);
    }

    private void buildUI() {
        getContentPane().setBackground(Theme.BG_DARK);
        setLayout(new BorderLayout());
        add(buildHeader(), BorderLayout.NORTH);
        add(new DiagnosisPanel(), BorderLayout.CENTER);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(18, 24, 42));
        header.setPreferredSize(new Dimension(0, 64));
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, Theme.ACCENT_CYAN),
            new EmptyBorder(10, 20, 10, 20)
        ));

        JLabel title = new JLabel("Sistem Pakar Diagnosa Penyakit");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Theme.ACCENT_CYAN);

        JLabel badge = new JLabel("  Rule-Based  &  Weight-Based  ");
        badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        badge.setForeground(new Color(18, 24, 42));
        badge.setBackground(Theme.ACCENT_CYAN);
        badge.setOpaque(true);
        badge.setBorder(new EmptyBorder(5, 12, 5, 12));

        header.add(title, BorderLayout.CENTER);
        header.add(badge, BorderLayout.EAST);
        return header;
    }
}