package view;

import javax.swing.Icon;
import java.awt.*;

public class DiceIcon implements Icon {
    private final int size;
    private final int value;     // 0..6  (0 = leer)
    private final boolean held;  // optische Markierung

    public DiceIcon(int value, int size, boolean held) {
        int v = value;
        if (v < 0) v = 0;
        if (v > 6) v = 6;
        this.value = v;
        this.size = Math.max(16, size);
        this.held = held;
    }

    @Override public int getIconWidth()  { return size; }
    @Override public int getIconHeight() { return size; }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Hintergrund
        g2.setColor(held ? new Color(235, 235, 235) : Color.WHITE);
        g2.fillRoundRect(x, y, size, size, size/5, size/5);

        // Rahmen
        g2.setColor(Color.DARK_GRAY);
        g2.drawRoundRect(x, y, size-1, size-1, size/5, size/5);

        // Pips
        if (value != 0) {
            g2.setColor(Color.BLACK);
            int r = Math.max(2, size/10);
            int cx1 = x + size/4,   cx2 = x + size/2,   cx3 = x + 3*size/4;
            int cy1 = y + size/4,   cy2 = y + size/2,   cy3 = y + 3*size/4;

            drawPip(g2, value, r, cx1, cx2, cx3, cy1, cy2, cy3);
        }

        g2.dispose();
    }

    private static void drawPip(Graphics2D g2, int value, int r,
                                int cx1, int cx2, int cx3, int cy1, int cy2, int cy3) {
        switch (value) {
            case 1: fill(g2, cx2, cy2, r); break;
            case 2: fill(g2, cx1, cy1, r); fill(g2, cx3, cy3, r); break;
            case 3: fill(g2, cx1, cy1, r); fill(g2, cx2, cy2, r); fill(g2, cx3, cy3, r); break;
            case 4: fill(g2, cx1, cy1, r); fill(g2, cx3, cy1, r); fill(g2, cx1, cy3, r); fill(g2, cx3, cy3, r); break;
            case 5: fill(g2, cx1, cy1, r); fill(g2, cx3, cy1, r); fill(g2, cx2, cy2, r); fill(g2, cx1, cy3, r); fill(g2, cx3, cy3, r); break;
            case 6: fill(g2, cx1, cy1, r); fill(g2, cx1, cy2, r); fill(g2, cx1, cy3, r);
                    fill(g2, cx3, cy1, r); fill(g2, cx3, cy2, r); fill(g2, cx3, cy3, r); break;
            default: break; // 0 => keine Pips
        }
    }

    private static void fill(Graphics2D g2, int cx, int cy, int r) {
        g2.fillOval(cx - r, cy - r, 2*r, 2*r);
    }
}
