package ekspertsystem.gui;

import ekspertsystem.model.DiagnosisResult;
import ekspertsystem.model.Disease;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ResultCard extends JPanel {

    private final JLabel diseaseLabel;
    private final JLabel categoryLabel;
    private final JLabel confidenceLabel;
    private final JProgressBar confidenceBar;
    private final JTextArea recommendationArea;
    private Color accentColor = Theme.BORDER_COLOR;

    public ResultCard() {
        setLayout(new BorderLayout(10, 6));
        setBackground(Theme.BG_CARD);
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1),
            new EmptyBorder(10, 14, 10, 14)
        ));
        setPreferredSize(new Dimension(400, 155));

        // Baris atas: nama penyakit + kategori
        JPanel topRow = new JPanel(new BorderLayout(8, 0));
        topRow.setOpaque(false);

        diseaseLabel = new JLabel("—");
        diseaseLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        diseaseLabel.setForeground(Theme.TEXT_MUTED);

        categoryLabel = new JLabel("");
        categoryLabel.setFont(Theme.FONT_SMALL);
        categoryLabel.setForeground(Theme.BG_DARK);
        categoryLabel.setOpaque(true);
        categoryLabel.setBorder(new EmptyBorder(2, 8, 2, 8));

        topRow.add(diseaseLabel, BorderLayout.CENTER);
        topRow.add(categoryLabel, BorderLayout.EAST);
        add(topRow, BorderLayout.NORTH);

        // Bagian tengah: bar kepercayaan
        JPanel midPanel = new JPanel(new BorderLayout(6, 0));
        midPanel.setOpaque(false);

        confidenceLabel = new JLabel("Confidence: —");
        confidenceLabel.setFont(Theme.FONT_SMALL);
        confidenceLabel.setForeground(Theme.TEXT_SECONDARY);

        confidenceBar = new JProgressBar(0, 100);
        confidenceBar.setValue(0);
        confidenceBar.setBackground(Theme.BG_INPUT);
        confidenceBar.setForeground(Theme.ACCENT_CYAN);
        confidenceBar.setPreferredSize(new Dimension(300, 10));
        confidenceBar.setBorderPainted(false);
        confidenceBar.setStringPainted(false);
        // Use BasicProgressBarUI to avoid Windows XPStyle rendering crash
        confidenceBar.setUI(new javax.swing.plaf.ba sic.BasicProgressBarUI() {
            @Override protected Color getSelectionBackground() { return Theme.TEXT_SECONDARY; }
            @Override protected Color getSelectionForeground() { return Theme.BG_DARK; }
        });

        midPanel.add(confidenceLabel, BorderLayout.NORTH);
        midPanel.add(confidenceBar, BorderLayout.CENTER);
        add(midPanel, BorderLayout.CENTER);

        // Bagian bawah : rekomendasi
        recommendationArea = new JTextArea("—");
        recommendationArea.setFont(Theme.FONT_SMALL);
        recommendationArea.setForeground(Theme.TEXT_SECONDARY);
        recommendationArea.setBackground(Theme.BG_CARD);
        recommendationArea.setEditable(false);
        recommendationArea.setLineWrap(true);
        recommendationArea.setWrapStyleWord(true);
        recommendationArea.setBorder(null);
        add(recommendationArea, BorderLayout.SOUTH);
    }

    public void update(DiagnosisResult result) {
        Disease d = result.getDisease();
        accentColor = Theme.getDiseaseColor(d);

        diseaseLabel.setText(d.getName());
        diseaseLabel.setForeground(accentColor);

        categoryLabel.setText(" " + d.getCategory() + " ");
        categoryLabel.setBackground(accentColor);
        categoryLabel.setForeground(d == Disease.TIDAK_TERDIAGNOSA ? Theme.TEXT_PRIMARY : Theme.BG_DARK);

        int pct = (int)(result.getConfidenceScore() * 100);
        confidenceLabel.setText("Confidence: " + result.getConfidencePercent());
        confidenceBar.setValue(pct);
        confidenceBar.setForeground(accentColor);

        recommendationArea.setText("💡 " + d.getRecommendation());
        recommendationArea.setForeground(Theme.TEXT_SECONDARY);

        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(accentColor, 1),
            new EmptyBorder(10, 14, 10, 14)
        ));
        repaint();
    }

    public void reset() {
        accentColor = Theme.BORDER_COLOR;
        diseaseLabel.setText("—");
        diseaseLabel.setForeground(Theme.TEXT_MUTED);
        categoryLabel.setText("");
        categoryLabel.setBackground(Theme.BG_CARD);
        confidenceLabel.setText("Confidence: —");
        confidenceBar.setValue(0);
        confidenceBar.setForeground(Theme.ACCENT_CYAN);
        recommendationArea.setText("—");
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1),
            new EmptyBorder(10, 14, 10, 14)
        ));
        repaint();
    }
}