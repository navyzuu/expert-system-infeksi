package ekspertsystem.gui;

import ekspertsystem.engine.RuleBasedEngine;
import ekspertsystem.engine.WeightBasedEngine;
import ekspertsystem.model.DiagnosisResult;
import ekspertsystem.model.Symptom;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;

public class DiagnosisPanel extends JPanel {

    private final Map<Symptom, SymptomCard> cardMap = new LinkedHashMap<>();
    private final RuleBasedEngine   ruleEngine   = new RuleBasedEngine();
    private final WeightBasedEngine weightEngine = new WeightBasedEngine();

    private ResultCard ruleResultCard;
    private ResultCard weightResultCard;
    private JTextArea  ruleExplanationArea;
    private JTextArea  weightExplanationArea;

    private static final Object[][] GROUPS = {
        { "Influenza",      Theme.COLOR_INFLUENZA,
          Symptom.DEMAM_RINGAN, Symptom.BATUK_KERING, Symptom.PILEK, Symptom.SAKIT_TENGGOROKAN },
        { "Demam Berdarah", Theme.COLOR_DBD,
          Symptom.DEMAM_TINGGI, Symptom.NYERI_SENDI, Symptom.RUAM_KULIT, Symptom.MUAL_MUNTAH },
        { "Diabetes",       Theme.COLOR_DIABETES,
          Symptom.SERING_HAUS, Symptom.SERING_BAK, Symptom.MUDAH_LELAH, Symptom.LUKA_SULIT_SEMBUH },
        { "Hipertensi",     Theme.COLOR_HIPERTENSI,
          Symptom.SAKIT_KEPALA, Symptom.PUSING, Symptom.PENGLIHATAN_KABUR,
          Symptom.TEKANAN_DARAH_TINGGI, Symptom.MIMISAN }
    };

    public DiagnosisPanel() {
        setBackground(Theme.BG_DARK);
        setLayout(new BorderLayout(0, 0));
        setBorder(new EmptyBorder(16, 16, 16, 16));
        buildUI();
    }

    private void buildUI() {
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.setBackground(Theme.BG_DARK);
        split.setBorder(null);
        split.setDividerSize(8);
        split.setDividerLocation(660);
        split.setResizeWeight(0.6);
        split.setLeftComponent(buildSymptomPanel());
        split.setRightComponent(buildResultPanel());
        add(split, BorderLayout.CENTER);
    }

    // ─── LEFT ─────────────────────────────────────────────────────────────────

    private JPanel buildSymptomPanel() {
        JPanel outer = new JPanel(new BorderLayout(0, 10));
        outer.setBackground(Theme.BG_DARK);
        outer.setBorder(new EmptyBorder(0, 0, 10, 10));

        JLabel title = new JLabel("Pilih Gejala yang Dialami");
        title.setFont(new Font("Segoe UI", Font.BOLD, 15));
        title.setForeground(Theme.TEXT_PRIMARY);
        title.setBorder(new EmptyBorder(0, 0, 6, 0));
        outer.add(title, BorderLayout.NORTH);

        JPanel groupsPanel = new JPanel();
        groupsPanel.setLayout(new BoxLayout(groupsPanel, BoxLayout.Y_AXIS));
        groupsPanel.setBackground(Theme.BG_DARK);

        for (Object[] group : GROUPS) {
            groupsPanel.add(buildGroupPanel(group));
            groupsPanel.add(Box.createVerticalStrut(10));
        }

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnRow.setOpaque(false);
        JButton diagnoseBtn = makeButton("Diagnosa", Theme.ACCENT_CYAN,  new Color(10, 15, 30));
        JButton resetBtn    = makeButton("Reset",    Theme.BG_INPUT,      Theme.TEXT_SECONDARY);
        diagnoseBtn.addActionListener(e -> runDiagnosis());
        resetBtn.addActionListener(e -> resetAll());
        btnRow.add(diagnoseBtn);
        btnRow.add(resetBtn);

        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setOpaque(false);
        center.add(groupsPanel, BorderLayout.CENTER);
        center.add(btnRow,      BorderLayout.SOUTH);

        outer.add(center, BorderLayout.CENTER);
        return outer;
    }

    private JPanel buildGroupPanel(Object[] group) {
        String groupTitle = (String) group[0];
        Color  color      = (Color)  group[1];
        int    count      = group.length - 2;

        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setBackground(Theme.BG_DARK);
        panel.setAlignmentX(LEFT_ALIGNMENT);

        JLabel label = new JLabel("  " + groupTitle);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(color);
        label.setOpaque(true);
        label.setBackground(Theme.BG_DARK);
        label.setBorder(BorderFactory.createMatteBorder(0, 3, 0, 0, color));
        label.setPreferredSize(new Dimension(0, 24));
        panel.add(label, BorderLayout.NORTH);

        // 3 columns max, pad incomplete rows with blanks
        int cols = Math.min(3, count);
        int rows = (int) Math.ceil((double) count / cols);
        JPanel grid = new JPanel(new GridLayout(rows, cols, 8, 8));
        grid.setBackground(Theme.BG_DARK);

        for (int i = 2; i < group.length; i++) {
            Symptom s = (Symptom) group[i];
            SymptomCard card = new SymptomCard(s, color);
            cardMap.put(s, card);
            grid.add(card);
        }

        int remainder = (cols * rows) - count;
        for (int i = 0; i < remainder; i++) {
            JPanel blank = new JPanel();
            blank.setOpaque(false);
            grid.add(blank);
        }

        panel.add(grid, BorderLayout.CENTER);
        return panel;
    }

    // ─── RIGHT ────────────────────────────────────────────────────────────────

    private JPanel buildResultPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Theme.BG_DARK);
        panel.setBorder(new EmptyBorder(0, 8, 0, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx   = 0;
        gbc.weightx = 1.0;
        gbc.fill    = GridBagConstraints.HORIZONTAL;
        int row = 0;

        JLabel header = new JLabel("Hasil Diagnosis");
        header.setFont(new Font("Segoe UI", Font.BOLD, 15));
        header.setForeground(Theme.TEXT_PRIMARY);
        gbc.gridy = row++; gbc.insets = new Insets(0, 0, 12, 0);
        panel.add(header, gbc);

        gbc.gridy = row++; gbc.insets = new Insets(0, 0, 4, 0);
        panel.add(sectionLabel("Metode 1 : Rule-Based", Theme.ACCENT_BLUE), gbc);

        ruleResultCard = new ResultCard();
        gbc.gridy = row++; gbc.insets = new Insets(0, 0, 4, 0);
        panel.add(ruleResultCard, gbc);

        ruleExplanationArea = buildTextArea();
        gbc.gridy = row++; gbc.insets = new Insets(0, 0, 16, 0);
        panel.add(scrollWrap(ruleExplanationArea, 130), gbc);

        gbc.gridy = row++; gbc.insets = new Insets(0, 0, 4, 0);
        panel.add(sectionLabel("Metode 2 : Weight-Based", Theme.ACCENT_PURPLE), gbc);

        weightResultCard = new ResultCard();
        gbc.gridy = row++; gbc.insets = new Insets(0, 0, 4, 0);
        panel.add(weightResultCard, gbc);

        weightExplanationArea = buildTextArea();
        gbc.gridy = row++; gbc.insets = new Insets(0, 0, 0, 0);
        panel.add(scrollWrap(weightExplanationArea, 130), gbc);

        gbc.gridy = row; gbc.weighty = 1.0; gbc.fill = GridBagConstraints.BOTH;
        JPanel filler = new JPanel(); filler.setOpaque(false);
        panel.add(filler, gbc);

        JScrollPane outer = new JScrollPane(panel);
        outer.setBorder(null);
        outer.getViewport().setBackground(Theme.BG_DARK);
        outer.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Theme.BG_DARK);
        wrapper.add(outer, BorderLayout.CENTER);
        return wrapper;
    }

    // ─── Logic ────────────────────────────────────────────────────────────────

    private void runDiagnosis() {
        Set<Symptom> selected = getSelected();
        if (selected.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Silakan pilih minimal satu gejala terlebih dahulu.",
                "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        DiagnosisResult rr = ruleEngine.diagnose(selected);
        DiagnosisResult wr = weightEngine.diagnose(selected);
        ruleResultCard.update(rr);
        weightResultCard.update(wr);
        ruleExplanationArea.setText(rr.getExplanation());
        weightExplanationArea.setText(wr.getExplanation());
        ruleExplanationArea.setCaretPosition(0);
        weightExplanationArea.setCaretPosition(0);
    }

    private void resetAll() {
        cardMap.values().forEach(c -> c.setSelected(false));
        ruleResultCard.reset();
        weightResultCard.reset();
        String msg = "Belum ada diagnosis. Pilih gejala lalu klik Diagnosa.";
        ruleExplanationArea.setText(msg);
        weightExplanationArea.setText(msg);
    }

    private Set<Symptom> getSelected() {
        Set<Symptom> sel = new LinkedHashSet<>();
        cardMap.forEach((s, c) -> { if (c.isSelected()) sel.add(s); });
        return sel;
    }

    // ─── Helpers ──────────────────────────────────────────────────────────────

    private JLabel sectionLabel(String text, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.FONT_LABEL);
        l.setForeground(color);
        return l;
    }

    private JTextArea buildTextArea() {
        JTextArea area = new JTextArea("Belum ada diagnosis. Pilih gejala lalu klik Diagnosa.");
        area.setFont(Theme.FONT_MONO);
        area.setForeground(Theme.TEXT_SECONDARY);
        area.setBackground(Theme.BG_INPUT);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(new EmptyBorder(8, 10, 8, 10));
        return area;
    }

    private JScrollPane scrollWrap(JTextArea area, int height) {
        JScrollPane sp = new JScrollPane(area);
        sp.setBorder(BorderFactory.createLineBorder(Theme.BORDER_COLOR));
        sp.setPreferredSize(new Dimension(400, height));
        sp.setBackground(Theme.BG_INPUT);
        return sp;
    }

    private JButton makeButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9, 22, 9, 22));
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btn.setBackground(bg.brighter()); }
            @Override public void mouseExited(MouseEvent e)  { btn.setBackground(bg); }
        });
        return btn;
    }
}