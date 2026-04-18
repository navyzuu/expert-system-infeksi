package ekspertsystem.gui;

import ekspertsystem.model.Symptom;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class SymptomCard extends JPanel {

    private boolean selected = false;
    private final Color accentColor;

    private static final int CARD_W = 200;
    private static final int CARD_H = 58;

    public SymptomCard(Symptom symptom, Color color) {
        this.accentColor = color;

        setLayout(new BorderLayout(0, 2));
        setPreferredSize(new Dimension(CARD_W, CARD_H));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setOpaque(true);

        // Split display name: short title + detail in parentheses
        String full = symptom.getDisplayName();
        int parenIdx = full.indexOf('(');
        String shortName = parenIdx > 0 ? full.substring(0, parenIdx).trim() : full;
        String detail    = parenIdx > 0 ? full.substring(parenIdx).trim() : "";

        JLabel nameLabel = new JLabel(shortName);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        nameLabel.setForeground(Theme.TEXT_PRIMARY);

        JLabel detailLabel = new JLabel("<html>" + detail + "</html>");
        detailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        detailLabel.setForeground(Theme.TEXT_SECONDARY);

        JPanel inner = new JPanel();
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.setOpaque(false);
        inner.setBorder(new EmptyBorder(8, 10, 8, 8));
        inner.add(nameLabel);
        if (!detail.isEmpty()) inner.add(detailLabel);

        // Make inner and labels non-interactive so clicks pass through to this panel
        inner.setFocusable(false);
        nameLabel.setFocusable(false);
        detailLabel.setFocusable(false);

        add(inner, BorderLayout.CENTER);
        applyStyle();

        // Single listener on THIS panel only — no child listeners
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                selected = !selected;
                applyStyle();
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!selected) setBackground(accentColor.darker().darker());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                if (!selected) setBackground(Theme.BG_CARD);
            }
        });
    }

    private void applyStyle() {
        if (selected) {
            setBackground(accentColor);
            setBorder(BorderFactory.createLineBorder(accentColor, 2));
        } else {
            setBackground(Theme.BG_CARD);
            setBorder(BorderFactory.createLineBorder(accentColor.darker(), 1));
        }
        repaint();
    }

    public boolean isSelected()          { return selected; }
    public void setSelected(boolean sel) { selected = sel; applyStyle(); }
}